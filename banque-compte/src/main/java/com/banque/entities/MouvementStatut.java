package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mvt_statut")
public class MouvementStatut {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mvt_statut")
    private Integer idMvtStatut;
    
    @Column(name = "date_mvt", nullable = false)
    private LocalDateTime dateMouvement;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_compte", nullable = false)
    private Compte compte;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_statut", nullable = false)
    private Statut statut;
    
    // Constructeurs
    public MouvementStatut() {}
    
    public MouvementStatut(LocalDateTime dateMouvement, Compte compte, Statut statut) {
        this.dateMouvement = dateMouvement;
        this.compte = compte;
        this.statut = statut;
    }
    
    // Getters et Setters
    public Integer getIdMvtStatut() {
        return idMvtStatut;
    }
    
    public void setIdMvtStatut(Integer idMvtStatut) {
        this.idMvtStatut = idMvtStatut;
    }
    
    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }
    
    public void setDateMouvement(LocalDateTime dateMouvement) {
        this.dateMouvement = dateMouvement;
    }
    
    public Compte getCompte() {
        return compte;
    }
    
    public void setCompte(Compte compte) {
        this.compte = compte;
    }
    
    public Statut getStatut() {
        return statut;
    }
    
    public void setStatut(Statut statut) {
        this.statut = statut;
    }
}