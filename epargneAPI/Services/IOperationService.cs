using System.Collections.Generic;
using System.Threading.Tasks;
using EpargneAPI.DTOs;
using EpargneAPI.Models;
using Microsoft.AspNetCore.Mvc;

namespace EpargneAPI.Services
{
    public interface IOperationService
    {
        Task<(OperationResultDTO? Operation, ActionResult? Error)> EffectuerDepot(string numeroCompte, decimal montant, int idProduit, string? description = null);
        Task<OperationEpargne?> GetOperationById(int id);
        Task<(CompteEpargne? Compte, ActionResult? Error)> GetSoldeCompte(string numeroCompte);
        Task<(decimal Solde, ActionResult? Error)> CalculerSoldeParOperations(string numeroCompte);
        Task<List<ProduitEpargneDTO>> GetAllProduits();
    }
}
