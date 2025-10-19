package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historique_statut_pret")
public class HistoriqueStatutPret {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historique")
    private Integer idHistorique;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pret", nullable = false)
    private Pret pret;
    
    @Column(name = "ancien_statut", length = 20)
    private String ancienStatut;
    
    @Column(name = "nouveau_statut", length = 20)
    private String nouveauStatut;
    
    @Column(name = "date_changement")
    private LocalDateTime dateChangement;
    
    @Column(name = "commentaire", columnDefinition = "TEXT")
    private String commentaire;
    
    // Constructeurs
    public HistoriqueStatutPret() {
        this.dateChangement = LocalDateTime.now();
    }
    
    public HistoriqueStatutPret(Pret pret, String ancienStatut, String nouveauStatut, String commentaire) {
        this();
        this.pret = pret;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.commentaire = commentaire;
    }
    
    // Getters et Setters
    public Integer getIdHistorique() { return idHistorique; }
    public void setIdHistorique(Integer idHistorique) { this.idHistorique = idHistorique; }
    
    public Pret getPret() { return pret; }
    public void setPret(Pret pret) { this.pret = pret; }
    
    public String getAncienStatut() { return ancienStatut; }
    public void setAncienStatut(String ancienStatut) { this.ancienStatut = ancienStatut; }
    
    public String getNouveauStatut() { return nouveauStatut; }
    public void setNouveauStatut(String nouveauStatut) { this.nouveauStatut = nouveauStatut; }
    
    public LocalDateTime getDateChangement() { return dateChangement; }
    public void setDateChangement(LocalDateTime dateChangement) { this.dateChangement = dateChangement; }
    
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
