using System.ComponentModel.DataAnnotations;

namespace EpargneAPI.DTOs
{
    public class DepotEpargneDTO
    {
        [Required]
        [StringLength(30)]
        public string NumeroCompte { get; set; } = null!;
        
        [Required]
        [Range(0.01, double.MaxValue, ErrorMessage = "Le montant doit être supérieur à 0")]
        public decimal Montant { get; set; }
        
        [Required]
        public int IdProduit { get; set; }
        
        public string? Description { get; set; }
    }
}
