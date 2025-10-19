package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "remboursement")
public class Remboursement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_remboursement")
    private Integer idRemboursement;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_echeance", nullable = false)
    private Echeancier echeance;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pret", nullable = false)
    private Pret pret;
    
    @Column(name = "date_paiement")
    private LocalDateTime datePaiement;
    
    @Column(name = "montant_paye", nullable = false)
    private double montantPaye;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "mode_paiement", length = 20)
    private ModePaiement modePaiement;
    
    @Column(name = "reference_paiement", length = 100)
    private String referencePaiement;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Enums
    public enum ModePaiement {
        VIREMENT, PRELEVEMENT, CHEQUE, ESPECES
    }
    
    // Constructeurs
    public Remboursement() {
        this.createdAt = LocalDateTime.now();
        this.datePaiement = LocalDateTime.now();
    }
    
    public Remboursement(Echeancier echeance, Pret pret, double montantPaye, ModePaiement modePaiement) {
        this();
        this.echeance = echeance;
        this.pret = pret;
        this.montantPaye = montantPaye;
        this.modePaiement = modePaiement;
    }
    
    // Getters et Setters
    public Integer getIdRemboursement() { return idRemboursement; }
    public void setIdRemboursement(Integer idRemboursement) { this.idRemboursement = idRemboursement; }
    
    public Echeancier getEcheance() { return echeance; }
    public void setEcheance(Echeancier echeance) { this.echeance = echeance; }
    
    public Pret getPret() { return pret; }
    public void setPret(Pret pret) { this.pret = pret; }
    
    public LocalDateTime getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDateTime datePaiement) { this.datePaiement = datePaiement; }
    
    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) { this.montantPaye = montantPaye; }
    
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }
    
    public String getReferencePaiement() { return referencePaiement; }
    public void setReferencePaiement(String referencePaiement) { this.referencePaiement = referencePaiement; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
