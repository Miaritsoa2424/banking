using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;
using Microsoft.EntityFrameworkCore;

namespace EpargneAPI.Models
{
    [Table("operation_epargne")]
    public class OperationEpargne
    {
        [Key]
        [Column("id_operation")]
        public int IdOperation { get; set; }

        [Required]
        [Column("id_compte")]
        public int IdCompte { get; set; }

        [Required]
        [Column("id_type")]
        public int IdType { get; set; }

        [Required]
        [Column("montant")]
        [Precision(15, 2)]
        public decimal Montant { get; set; }

        [Column("date_operation")]
        public DateTime DateOperation { get; set; } = DateTime.Now;

        [Column("reference_transaction")]
        [StringLength(50)]
        public string? ReferenceTransaction { get; set; }

        [Column("description")]
        public string? Description { get; set; }

        // Navigation properties
        [ForeignKey("IdCompte")]
        [DeleteBehavior(DeleteBehavior.Cascade)]
        public virtual CompteEpargne Compte { get; set; } = null!;

        [ForeignKey("IdType")]
        [DeleteBehavior(DeleteBehavior.Restrict)]
        public virtual TypeOperation TypeOperation { get; set; } = null!;
    }
}
