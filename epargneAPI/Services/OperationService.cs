using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using EpargneAPI.Data;
using EpargneAPI.DTOs;
using EpargneAPI.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;
using System.Linq;

namespace EpargneAPI.Services
{
    public class OperationService : IOperationService
    {
        private readonly ApplicationDbContext _context;

        public OperationService(ApplicationDbContext context)
        {
            _context = context;
        }

        public async Task<(OperationResultDTO? Operation, ActionResult? Error)> EffectuerDepot(string numeroCompte, decimal montant, int idProduit, string? description = null)
        {
            // 1. Vérifier si le compte existe et est actif
            var compte = await _context.CompteEpargnes
                .FirstOrDefaultAsync(c => c.NumeroCompte == numeroCompte);

            if (compte == null)
            {
                return (null, new NotFoundObjectResult($"Le compte numéro {numeroCompte} n'existe pas."));
            }

            if (compte.Statut != "ACTIF")
            {
                return (null, new BadRequestObjectResult($"Le compte numéro {numeroCompte} n'est pas actif."));
            }

            // 2. Vérifier si le produit d'épargne correspond au compte
            if (compte.IdProduit != idProduit)
            {
                return (null, new BadRequestObjectResult("Le produit d'épargne ne correspond pas à ce compte."));
            }

            // 3. Vérifier le montant minimum du dépôt
            var produit = await _context.ProduitEpargnes.FindAsync(idProduit);
            if (produit != null && produit.MontantMinimum.HasValue && montant < produit.MontantMinimum.Value)
            {
                return (null, new BadRequestObjectResult($"Le montant minimum pour ce produit d'épargne est de {produit.MontantMinimum} Ar."));
            }

            using var transaction = await _context.Database.BeginTransactionAsync();
            
            try
            {
                // 4. Créer l'opération de dépôt
                var operation = new OperationEpargne
                {
                    IdCompte = compte.IdCompte,
                    IdType = 1, // ID du type DEPOT
                    Montant = montant,
                    DateOperation = DateTime.UtcNow, // Use UTC time instead of local time
                    ReferenceTransaction = GenerateTransactionReference(),
                    Description = description ?? "Dépôt sur compte épargne"
                };

                _context.OperationEpargnes.Add(operation);

                // 5. Mettre à jour le solde du compte
                compte.Solde += montant;
                _context.Entry(compte).State = EntityState.Modified;

                await _context.SaveChangesAsync();
                await transaction.CommitAsync();

                // Create a DTO to return instead of the full entity
                var operationResult = new OperationResultDTO
                {
                    IdOperation = operation.IdOperation,
                    IdCompte = operation.IdCompte,
                    TypeOperation = "DEPOT", // Hardcoded for now, but could be fetched from DB
                    Montant = operation.Montant,
                    DateOperation = operation.DateOperation,
                    ReferenceTransaction = operation.ReferenceTransaction,
                    Description = operation.Description,
                    NumeroCompte = compte.NumeroCompte,
                    SoldeCompte = compte.Solde
                };

                return (operationResult, null);
            }
            catch (DbUpdateException ex)
            {
                await transaction.RollbackAsync();
                // Log more details about the exception
                var innerException = ex.InnerException != null ? $" Inner exception: {ex.InnerException.Message}" : "";
                return (null, new ObjectResult($"Erreur lors de l'enregistrement en base de données: {ex.Message}{innerException}")
                {
                    StatusCode = 500
                });
            }
            catch (Exception ex)
            {
                await transaction.RollbackAsync();
                return (null, new ObjectResult($"Erreur inattendue: {ex.Message}")
                {
                    StatusCode = 500
                });
            }
        }

        public async Task<OperationEpargne?> GetOperationById(int id)
        {
            return await _context.OperationEpargnes
                .Include(o => o.Compte)
                .Include(o => o.TypeOperation)
                .FirstOrDefaultAsync(o => o.IdOperation == id);
        }

        public async Task<(CompteEpargne? Compte, ActionResult? Error)> GetSoldeCompte(string numeroCompte)
        {
            // Vérifier si le compte existe
            var compte = await _context.CompteEpargnes
                .Include(c => c.Produit)
                .FirstOrDefaultAsync(c => c.NumeroCompte == numeroCompte);

            if (compte == null)
            {
                return (null, new NotFoundObjectResult($"Le compte numéro {numeroCompte} n'existe pas."));
            }

            // Si le compte est fermé, on peut ajouter une info supplémentaire
            if (compte.Statut == "FERME")
            {
                return (compte, new ObjectResult(new
                {
                    message = "Attention: Ce compte est fermé",
                    compte = compte
                })
                {
                    StatusCode = 200
                });
            }

            return (compte, null);
        }

        public async Task<(decimal Solde, ActionResult? Error)> CalculerSoldeParOperations(string numeroCompte)
        {
            // Vérifier si le compte existe
            var compte = await _context.CompteEpargnes
                .FirstOrDefaultAsync(c => c.NumeroCompte == numeroCompte);

            if (compte == null)
            {
                return (0, new NotFoundObjectResult($"Le compte numéro {numeroCompte} n'existe pas."));
            }

            // Récupérer toutes les opérations du compte
            var operations = await _context.OperationEpargnes
                .Include(o => o.TypeOperation)
                .Where(o => o.IdCompte == compte.IdCompte)
                .OrderBy(o => o.DateOperation)
                .ToListAsync();

            // Calculer le solde en fonction du type d'opération
            decimal soldeCalcule = 0;
            foreach (var operation in operations)
            {
                switch (operation.TypeOperation.Code)
                {
                    case "DEPOT":
                        soldeCalcule += operation.Montant;
                        break;
                    case "RETRAIT":
                        soldeCalcule -= operation.Montant;
                        break;
                    case "INTERET":
                        soldeCalcule += operation.Montant;
                        break;
                    case "FRAIS":
                        soldeCalcule -= operation.Montant;
                        break;
                    default:
                        // Pour les types inconnus, on peut les ignorer ou les logger
                        break;
                }
            }

            // Vérifier la cohérence avec le solde enregistré
            if (soldeCalcule != compte.Solde)
            {

                return (soldeCalcule, new ObjectResult(new
                {
                    soldeCalcule,
                })
                {
                    StatusCode = 200
                });
            }

            return (soldeCalcule, null);
        }

        public async Task<List<ProduitEpargneDTO>> GetAllProduits()
        {
            var produits = await _context.ProduitEpargnes
                .ToListAsync();
            
            var produitsDTO = new List<ProduitEpargneDTO>();
            
            foreach (var produit in produits)
            {
                // Get the latest interest rate for this product
                // Use local time without timezone consideration to avoid the error
                var now = DateTime.UtcNow.Date;
                
                var latestTaux = await _context.TauxEpargnes
                    .Where(t => t.IdProduit == produit.IdProduit)
                    .Where(t => t.DateFin == null || t.DateFin.Value.Date >= now)
                    .OrderByDescending(t => t.DateDebut)
                    .FirstOrDefaultAsync();
                
                var dto = new ProduitEpargneDTO
                {
                    IdProduit = produit.IdProduit,
                    Libelle = produit.Libelle,
                    Description = produit.Description,
                    MontantMinimum = produit.MontantMinimum,
                    TauxInteret = latestTaux?.TauxInteret ?? 0,  // Use 0 as default if no rate is found
                    DureeMinimum = produit.DureeMinimum ?? 0,
                };
                
                produitsDTO.Add(dto);
            }
            
            return produitsDTO;
        }

        // Méthode utilitaire pour générer une référence unique de transaction
        private string GenerateTransactionReference()
        {
            return $"TR-{DateTime.UtcNow:yyyyMMdd}-{Guid.NewGuid().ToString("N").Substring(0, 8).ToUpper()}";
        }
    }
}
