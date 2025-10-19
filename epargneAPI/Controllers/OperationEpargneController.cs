using System;
using System.Threading.Tasks;
using Microsoft.AspNetCore.Mvc;
using EpargneAPI.Models;
using EpargneAPI.DTOs;
using EpargneAPI.Services;
using System.Collections.Generic;

namespace EpargneAPI.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class OperationEpargneController : ControllerBase
    {
        private readonly IOperationService _operationService;

        public OperationEpargneController(IOperationService operationService)
        {
            _operationService = operationService;
        }

        // GET: api/OperationEpargne/produits - MOVE THIS BEFORE THE {id} ROUTE
        [HttpGet("produits")]
        [Route("produits")] // Explicitly define the route
        public async Task<ActionResult<IEnumerable<ProduitEpargneDTO>>> GetProduits()
        {
            try
            {
                var produits = await _operationService.GetAllProduits();
                return Ok(produits);
            }
            catch (Exception ex)
            {
                return StatusCode(500, $"Une erreur est survenue lors de la récupération des produits: {ex.Message}");
            }
        }

        // GET: api/OperationEpargne/valeur-solde/{numeroCompte}
        [HttpGet("valeur-solde/{numeroCompte}")]
        public async Task<ActionResult> GetValeurSoldeCompte(string numeroCompte)
        {
            try
            {
                var (soldeCalcule, error) = await _operationService.CalculerSoldeParOperations(numeroCompte);

                if (error != null)
                {
                    return error;
                }

                // Retourne simplement la valeur du solde calculé
                return Ok(new { solde = soldeCalcule });
            }
            catch (Exception ex)
            {
                return StatusCode(500, $"Une erreur est survenue lors de la récupération du solde: {ex.Message}");
            }
        }

        // POST: api/OperationEpargne/depot
        [HttpPost("depot")]
        public async Task<ActionResult> EffectuerDepot(string numeroCompte, decimal montant, int idProduit, string? description = null)
        {
            try
            {
                var (operation, error) = await _operationService.EffectuerDepot(numeroCompte, montant, idProduit, description);
                
                if (error != null)
                {
                    return error;
                }
                
                // Return the operation result DTO instead of the entity
                return Ok(operation);
            }
            catch (Exception ex)
            {
                // Return more details about the exception
                var innerException = ex.InnerException != null ? $" Inner exception: {ex.InnerException.Message}" : "";
                return StatusCode(500, $"Une erreur est survenue lors du dépôt: {ex.Message}{innerException}");
            }
        }

        // GET: api/OperationEpargne/5 - MOVE THIS AFTER THE MORE SPECIFIC ROUTES
        [HttpGet("{id:int}")] // Add constraint to only match integer IDs
        public async Task<ActionResult<OperationEpargne>> GetOperation(int id)
        {
            var operation = await _operationService.GetOperationById(id);

            if (operation == null)
            {
                return NotFound();
            }

            return operation;
        }

        // Nouvelle méthode pour récupérer l'historique des opérations d'un compte
        // GET: api/OperationEpargne/historique/{numeroCompte}
        // [HttpGet("historique/{numeroCompte}")]
        // public async Task<ActionResult> GetHistoriqueOperations(string numeroCompte)
        // {
        //     try
        //     {
        //         // Vérifier d'abord si le compte existe
        //         var (compte, error) = await _operationService.GetSoldeCompte(numeroCompte);
                
        //         if (error != null)
        //         {
        //             return error;
        //         }

        //         // Récupérer les opérations
        //         var operations = await _context.OperationEpargnes
        //             .Include(o => o.TypeOperation)
        //             .Where(o => o.Compte.NumeroCompte == numeroCompte)
        //             .OrderByDescending(o => o.DateOperation)
        //             .Select(o => new
        //             {
        //                 id = o.IdOperation,
        //                 type = o.TypeOperation.Libelle,
        //                 code = o.TypeOperation.Code,
        //                 montant = o.Montant,
        //                 date = o.DateOperation,
        //                 reference = o.ReferenceTransaction,
        //                 description = o.Description
        //             })
        //             .ToListAsync();

        //         var response = new
        //         {
        //             compte = new
        //             {
        //                 numeroCompte = compte!.NumeroCompte,
        //                 solde = compte.Solde,
        //                 statut = compte.Statut
        //             },
        //             operations
        //         };

        //         return Ok(response);
        //     }
        //     catch (Exception ex)
        //     {
        //         return StatusCode(500, $"Une erreur est survenue lors de la récupération de l'historique: {ex.Message}");
        //     }
        // }
    }
}


// curl -X POST "http://localhost:5154/api/OperationEpargne/depot?numeroCompte=LA-2024-001&montant=50000&idProduit=1&description=Test"
