package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pret")
public class Pret {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pret")
    private Integer idPret;
    
    @Column(name = "id_client", nullable = false)
    private Integer idClient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_pret", nullable = false)
    private TypePret typePret;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_taux", nullable = false)
    private TauxInteret tauxInteret;
    
    @OneToMany(mappedBy = "pret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Echeancier> echeanciers = new ArrayList<>();
    
    @OneToMany(mappedBy = "pret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Remboursement> remboursements = new ArrayList<>();
    
    @OneToMany(mappedBy = "pret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HistoriqueStatutPret> historiques = new ArrayList<>();
    
    @Column(name = "montant", nullable = false)
    private double montant;
    
    @Column(name = "duree_mois", nullable = false)
    private Integer dureeMois;
    
    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;
    
    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;
    
    @Column(name = "montant_mensuel", nullable = false)
    private double montantMensuel;
    
    @Column(name = "capital_restant", nullable = false)
    private double capitalRestant;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructeurs modifiés
    public Pret() {
        this.createdAt = LocalDateTime.now();
    }
    
    public Pret(Integer idClient, TypePret typePret, TauxInteret tauxInteret, double montant, 
                Integer dureeMois, LocalDateTime dateDebut, LocalDateTime dateFin) {
        this();
        this.idClient = idClient;
        this.typePret = typePret;
        this.tauxInteret = tauxInteret;
        this.montant = montant;
        this.dureeMois = dureeMois;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.capitalRestant = montant;
    }
    
    // Getters et Setters
    public Integer getIdPret() { return idPret; }
    public void setIdPret(Integer idPret) { this.idPret = idPret; }
    
    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }
    
    public TypePret getTypePret() { return typePret; }
    public void setTypePret(TypePret typePret) { this.typePret = typePret; }
    
    public TauxInteret getTauxInteret() { return tauxInteret; }
    public void setTauxInteret(TauxInteret tauxInteret) { this.tauxInteret = tauxInteret; }
    
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    
    public Integer getDureeMois() { return dureeMois; }
    public void setDureeMois(Integer dureeMois) { this.dureeMois = dureeMois; }
    
    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    
    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    
    public double getMontantMensuel() { return montantMensuel; }
    public void setMontantMensuel(double montantMensuel) { this.montantMensuel = montantMensuel; }
    
    public double getCapitalRestant() { return capitalRestant; }
    public void setCapitalRestant(double capitalRestant) { this.capitalRestant = capitalRestant; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public List<Echeancier> getEcheanciers() { return echeanciers; }
    public void setEcheanciers(List<Echeancier> echeanciers) { this.echeanciers = echeanciers; }
    
    public List<Remboursement> getRemboursements() { return remboursements; }
    public void setRemboursements(List<Remboursement> remboursements) { this.remboursements = remboursements; }
    
    public List<HistoriqueStatutPret> getHistoriques() { return historiques; }
    public void setHistoriques(List<HistoriqueStatutPret> historiques) { this.historiques = historiques; }
}