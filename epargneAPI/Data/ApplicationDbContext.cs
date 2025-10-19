using EpargneAPI.Models;
using Microsoft.EntityFrameworkCore;

namespace EpargneAPI.Data
{
    public class ApplicationDbContext : DbContext
    {
        public ApplicationDbContext(DbContextOptions<ApplicationDbContext> options)
            : base(options)
        {
        }

        public DbSet<ProduitEpargne> ProduitEpargnes { get; set; }
        public DbSet<TauxEpargne> TauxEpargnes { get; set; }
        public DbSet<CompteEpargne> CompteEpargnes { get; set; }
        public DbSet<TypeOperation> TypeOperations { get; set; }
        public DbSet<OperationEpargne> OperationEpargnes { get; set; }
        public DbSet<InteretEpargne> InteretEpargnes { get; set; }

        protected override void OnModelCreating(ModelBuilder modelBuilder)
        {
            base.OnModelCreating(modelBuilder);

            // Configuration ProduitEpargne
            modelBuilder.Entity<ProduitEpargne>()
                .HasMany(p => p.TauxEpargnes)
                .WithOne(t => t.Produit)
                .HasForeignKey(t => t.IdProduit)
                .OnDelete(DeleteBehavior.Cascade);

            modelBuilder.Entity<ProduitEpargne>()
                .HasMany(p => p.CompteEpargnes)
                .WithOne(c => c.Produit)
                .HasForeignKey(c => c.IdProduit)
                .OnDelete(DeleteBehavior.Restrict);

            // Configuration CompteEpargne
            modelBuilder.Entity<CompteEpargne>()
                .Property(c => c.Statut)
                .HasDefaultValue("ACTIF")
                .HasConversion<string>();

            modelBuilder.Entity<CompteEpargne>()
                .HasMany(c => c.Operations)
                .WithOne(o => o.Compte)
                .HasForeignKey(o => o.IdCompte)
                .OnDelete(DeleteBehavior.Cascade);

            modelBuilder.Entity<CompteEpargne>()
                .HasMany(c => c.Interets)
                .WithOne(i => i.Compte)
                .HasForeignKey(i => i.IdCompte)
                .OnDelete(DeleteBehavior.Cascade);

            // Configuration TypeOperation
            modelBuilder.Entity<TypeOperation>()
                .HasMany(t => t.Operations)
                .WithOne(o => o.TypeOperation)
                .HasForeignKey(o => o.IdType)
                .OnDelete(DeleteBehavior.Restrict);

            // Configuration TauxEpargne
            modelBuilder.Entity<TauxEpargne>()
                .HasMany(t => t.InteretsEpargne)
                .WithOne(i => i.Taux)
                .HasForeignKey(i => i.IdTaux)
                .OnDelete(DeleteBehavior.Restrict);

            // Données initiales pour TypeOperation
            modelBuilder.Entity<TypeOperation>().HasData(
                new TypeOperation { IdType = 1, Code = "DEPOT", Libelle = "Dépôt en compte" },
                new TypeOperation { IdType = 2, Code = "RETRAIT", Libelle = "Retrait en compte" },
                new TypeOperation { IdType = 3, Code = "INTERET", Libelle = "Intérêt crédité" },
                new TypeOperation { IdType = 4, Code = "FRAIS", Libelle = "Frais de gestion" }
            );
        }
    }
}
