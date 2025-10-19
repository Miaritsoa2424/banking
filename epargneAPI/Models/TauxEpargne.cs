using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using Microsoft.EntityFrameworkCore;

namespace EpargneAPI.Models
{
    [Table("taux_epargne")]
    public class TauxEpargne
    {
        [Key]
        [Column("id_taux")]
        public int IdTaux { get; set; }

        [Required]
        [Column("id_produit")]
        public int IdProduit { get; set; }

        [Required]
        [Column("taux_interet")]
        [Precision(5, 2)]
        public decimal TauxInteret { get; set; }

        [Required]
        [Column("date_debut")]
        public DateTime DateDebut { get; set; }

        [Column("date_fin")]
        public DateTime? DateFin { get; set; }

        // Navigation properties
        [ForeignKey("IdProduit")]
        [DeleteBehavior(DeleteBehavior.Cascade)]
        public virtual ProduitEpargne Produit { get; set; } = null!;
        
        public virtual ICollection<InteretEpargne> InteretsEpargne { get; set; } = new List<InteretEpargne>();
    }
}
