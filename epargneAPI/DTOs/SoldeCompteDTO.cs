namespace EpargneAPI.DTOs
{
    public class SoldeCompteDTO
    {
        public string NumeroCompte { get; set; } = null!;
        public decimal Solde { get; set; }
        public string Statut { get; set; } = null!;
        public DateTime DateOuverture { get; set; }
        public string LibelleProduit { get; set; } = null!;
        public string? Message { get; set; }
    }
}
