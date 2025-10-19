package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "taux_interet")
public class TauxInteret {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_taux")
    private Integer idTaux;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type_pret", nullable = false)
    private TypePret typePret;
    
    @OneToMany(mappedBy = "tauxInteret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Pret> prets = new ArrayList<>();
    
    @Column(name = "taux_annuel", nullable = false)
    private double tauxAnnuel;
    
    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;
    
    @Column(name = "date_fin")
    private LocalDateTime dateFin;
    
    @Column(name = "actif")
    private Boolean actif = true;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructeurs
    public TauxInteret() {
        this.createdAt = LocalDateTime.now();
    }
    
    public TauxInteret(TypePret typePret, double tauxAnnuel, LocalDateTime dateDebut) {
        this();
        this.typePret = typePret;
        this.tauxAnnuel = tauxAnnuel;
        this.dateDebut = dateDebut;
    }
    
    // Getters et Setters
    public Integer getIdTaux() { return idTaux; }
    public void setIdTaux(Integer idTaux) { this.idTaux = idTaux; }
    
    public TypePret getTypePret() { return typePret; }
    public void setTypePret(TypePret typePret) { this.typePret = typePret; }
    
    public List<Pret> getPrets() { return prets; }
    public void setPrets(List<Pret> prets) { this.prets = prets; }
    
    public double getTauxAnnuel() { return tauxAnnuel; }
    public void setTauxAnnuel(double tauxAnnuel) { this.tauxAnnuel = tauxAnnuel; }
    
    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    
    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    
    public Boolean getActif() { return actif; }
    public void setActif(Boolean actif) { this.actif = actif; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
