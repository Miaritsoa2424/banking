package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "types_pret")
public class TypePret {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_type_pret")
    private Integer idTypePret;
    
    @Column(name = "nom_type", nullable = false, length = 100)
    private String nomType;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "duree_max_mois")
    private Integer dureeMaxMois;
    
    @Column(name = "montant_min")
    private double montantMin;
    
    @Column(name = "montant_max")
    private double montantMax;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "typePret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TauxInteret> tauxInterets = new ArrayList<>();
    
    @OneToMany(mappedBy = "typePret", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Pret> prets = new ArrayList<>();
    
    // Constructeurs
    public TypePret() {
        this.createdAt = LocalDateTime.now();
    }
    
    public TypePret(String nomType, String description, Integer dureeMaxMois, 
                   double montantMin, double montantMax) {
        this();
        this.nomType = nomType;
        this.description = description;
        this.dureeMaxMois = dureeMaxMois;
        this.montantMin = montantMin;
        this.montantMax = montantMax;
    }
    
    // Getters et Setters
    public Integer getIdTypePret() { return idTypePret; }
    public void setIdTypePret(Integer idTypePret) { this.idTypePret = idTypePret; }
    
    public String getNomType() { return nomType; }
    public void setNomType(String nomType) { this.nomType = nomType; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getDureeMaxMois() { return dureeMaxMois; }
    public void setDureeMaxMois(Integer dureeMaxMois) { this.dureeMaxMois = dureeMaxMois; }
    
    public double getMontantMin() { return montantMin; }
    public void setMontantMin(double montantMin) { this.montantMin = montantMin; }
    
    public double getMontantMax() { return montantMax; }
    public void setMontantMax(double montantMax) { this.montantMax = montantMax; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public List<TauxInteret> getTauxInterets() { return tauxInterets; }
    public void setTauxInterets(List<TauxInteret> tauxInterets) { this.tauxInterets = tauxInterets; }
    
    public List<Pret> getPrets() { return prets; }
    public void setPrets(List<Pret> prets) { this.prets = prets; }
}
