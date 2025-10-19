using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace EpargneAPI.Models
{
    [Table("type_operation")]
    public class TypeOperation
    {
        [Key]
        [Column("id_type")]
        public int IdType { get; set; }

        [Required]
        [Column("code")]
        [StringLength(20)]
        public string Code { get; set; } = null!;

        [Required]
        [Column("libelle")]
        [StringLength(100)]
        public string Libelle { get; set; } = null!;

        // Navigation properties
        public virtual ICollection<OperationEpargne> Operations { get; set; } = new List<OperationEpargne>();
    }
}
