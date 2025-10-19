using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace EpargneAPI.Models
{
    [Table("produit_epargne")]
    public class ProduitEpargne
    {
        [Key]
        [Column("id_produit")]
        public int IdProduit { get; set; }

        [Required]
        [Column("libelle")]
        [StringLength(100)]
        public string Libelle { get; set; } = null!;

        [Column("description")]
        public string? Description { get; set; }

        [Column("duree_minimum")]
        public int? DureeMinimum { get; set; }

        [Column("montant_minimum")]
        [Precision(15, 2)]
        public decimal? MontantMinimum { get; set; }

        [Column("penalite_retrait_anticipe")]
        [Precision(5, 2)]
        public decimal PenaliteRetraitAnticipe { get; set; }

        // Navigation properties
        public virtual ICollection<TauxEpargne> TauxEpargnes { get; set; } = new List<TauxEpargne>();
        public virtual ICollection<CompteEpargne> CompteEpargnes { get; set; } = new List<CompteEpargne>();
    }
}
