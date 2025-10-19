using System;

namespace EpargneAPI.DTOs
{
    public class OperationResultDTO
    {
        public int IdOperation { get; set; }
        public int IdCompte { get; set; }
        public string TypeOperation { get; set; } = null!;
        public decimal Montant { get; set; }
        public DateTime DateOperation { get; set; }
        public string ReferenceTransaction { get; set; } = null!;
        public string? Description { get; set; }
        public string NumeroCompte { get; set; } = null!;
        public decimal SoldeCompte { get; set; }
    }
}
