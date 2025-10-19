using System;

namespace EpargneAPI.DTOs
{
    public class ProduitEpargneDTO
    {
        public int IdProduit { get; set; }
        public string Libelle { get; set; } = null!;
        public string? Description { get; set; }
        public decimal? MontantMinimum { get; set; }
        public decimal TauxInteret { get; set; }  // Latest interest rate
        public int DureeMinimum { get; set; }
    }
}
