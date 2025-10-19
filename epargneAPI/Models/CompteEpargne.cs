using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using Microsoft.EntityFrameworkCore;

namespace EpargneAPI.Models
{
    [Table("compte_epargne")]
    public class CompteEpargne
    {
        [Key]
        [Column("id_compte")]
        public int IdCompte { get; set; }

        [Required]
        [Column("numero_compte")]
        [StringLength(30)]
        public string NumeroCompte { get; set; } = null!;

        [Required]
        [Column("id_produit")]
        public int IdProduit { get; set; }

        [Column("date_ouverture")]
        public DateTime DateOuverture { get; set; } = DateTime.Now;

        [Column("solde")]
        [Precision(15, 2)]
        public decimal Solde { get; set; } = 0;

        [Column("statut")]
        [StringLength(20)]
        public string Statut { get; set; } = "ACTIF";

        // Navigation properties
        [ForeignKey("IdProduit")]
        [DeleteBehavior(DeleteBehavior.Restrict)]
        public virtual ProduitEpargne Produit { get; set; } = null!;
        
        public virtual ICollection<OperationEpargne> Operations { get; set; } = new List<OperationEpargne>();
        public virtual ICollection<InteretEpargne> Interets { get; set; } = new List<InteretEpargne>();
    }
}
