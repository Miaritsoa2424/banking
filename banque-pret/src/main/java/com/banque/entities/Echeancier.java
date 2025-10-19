package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "echeancier",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_pret", "numero_echeance"}))
public class Echeancier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_echeance")
    private Integer idEcheance;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pret", nullable = false)
    private Pret pret;
    
    @OneToMany(mappedBy = "echeance", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Remboursement> remboursements = new ArrayList<>();
    
    @Column(name = "numero_echeance", nullable = false)
    private Integer numeroEcheance;
    
    @Column(name = "date_echeance", nullable = false)
    private LocalDateTime dateEcheance;
    
    @Column(name = "montant_echeance", nullable = false)
    private double montantEcheance;
    
    @Column(name = "capital", nullable = false)
    private double capital;
    
    @Column(name = "interet", nullable = false)
    private double interet;
    
    @Column(name = "capital_restant", nullable = false)
    private double capitalRestant;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 20)
    private StatutEcheance statut = StatutEcheance.en_attente;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Enum pour le statut
    public enum StatutEcheance {
        en_attente, paye, en_retard  // Modification: utilisation de minuscules pour correspondre aux valeurs attendues dans la base de données
    }
    
    // Constructeurs modifiés
    public Echeancier() {
        this.createdAt = LocalDateTime.now();
        this.statut = StatutEcheance.en_attente; // Mise à jour de la référence à la valeur en minuscules
    }
    
    public Echeancier(Pret pret, Integer numeroEcheance, LocalDateTime dateEcheance, 
                     double montantEcheance, double capital, double interet, 
                     double capitalRestant) {
        this();
        this.pret = pret;
        this.numeroEcheance = numeroEcheance;
        this.dateEcheance = dateEcheance;
        this.montantEcheance = montantEcheance;
        this.capital = capital;
        this.interet = interet;
        this.capitalRestant = capitalRestant;
    }
    
    // Getters et Setters
    public Integer getIdEcheance() { return idEcheance; }
    public void setIdEcheance(Integer idEcheance) { this.idEcheance = idEcheance; }
    
    public Pret getPret() { return pret; }
    public void setPret(Pret pret) { this.pret = pret; }
    
    public List<Remboursement> getRemboursements() { return remboursements; }
    public void setRemboursements(List<Remboursement> remboursements) { this.remboursements = remboursements; }
    
    public Integer getNumeroEcheance() { return numeroEcheance; }
    public void setNumeroEcheance(Integer numeroEcheance) { this.numeroEcheance = numeroEcheance; }
    
    public LocalDateTime getDateEcheance() { return dateEcheance; }
    public void setDateEcheance(LocalDateTime dateEcheance) { this.dateEcheance = dateEcheance; }
    
    public double getMontantEcheance() { return montantEcheance; }
    public void setMontantEcheance(double montantEcheance) { this.montantEcheance = montantEcheance; }
    
    public double getCapital() { return capital; }
    public void setCapital(double capital) { this.capital = capital; }
    
    public double getInteret() { return interet; }
    public void setInteret(double interet) { this.interet = interet; }
    
    public double getCapitalRestant() { return capitalRestant; }
    public void setCapitalRestant(double capitalRestant) { this.capitalRestant = capitalRestant; }
    
    public StatutEcheance getStatut() { return statut; }
    public void setStatut(StatutEcheance statut) { this.statut = statut; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
