using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using Microsoft.EntityFrameworkCore;

namespace EpargneAPI.Models
{
    [Table("interet_epargne")]
    public class InteretEpargne
    {
        [Key]
        [Column("id_interet")]
        public int IdInteret { get; set; }

        [Required]
        [Column("id_compte")]
        public int IdCompte { get; set; }

        [Required]
        [Column("montant_interet")]
        [Precision(15, 2)]
        public decimal MontantInteret { get; set; }

        [Required]
        [Column("periode")]
        public DateTime Periode { get; set; }

        [Required]
        [Column("id_taux")]
        public int IdTaux { get; set; }

        [Column("date_calcul")]
        public DateTime DateCalcul { get; set; } = DateTime.Now;

        // Navigation properties
        [ForeignKey("IdCompte")]
        [DeleteBehavior(DeleteBehavior.Cascade)]
        public virtual CompteEpargne Compte { get; set; } = null!;

        [ForeignKey("IdTaux")]
        [DeleteBehavior(DeleteBehavior.Restrict)]
        public virtual TauxEpargne Taux { get; set; } = null!;
    }
}
