using System;
using System.Collections.Generic;

namespace EpargneAPI.DTOs
{
    public class HistoriqueOperationsDTO
    {
        public CompteInfoDTO Compte { get; set; } = null!;
        public List<OperationDTO> Operations { get; set; } = new List<OperationDTO>();
    }

    public class CompteInfoDTO
    {
        public string NumeroCompte { get; set; } = null!;
        public decimal Solde { get; set; }
        public string Statut { get; set; } = null!;
    }

    public class OperationDTO
    {
        public int Id { get; set; }
        public string Type { get; set; } = null!;
        public string Code { get; set; } = null!;
        public decimal Montant { get; set; }
        public DateTime Date { get; set; }
        public string? Reference { get; set; }
        public string? Description { get; set; }
    }
}
