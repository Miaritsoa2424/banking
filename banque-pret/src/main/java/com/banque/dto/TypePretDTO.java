package com.banque.dto;

public class TypePretDTO implements java.io.Serializable {
    private Integer idTypePret;
    private String nom;
    private String description;
    private Integer dureeMaxMois;
    private double montantMin;
    private double montantMax;
    private double tauxAnnuel; // Ajout du champ tauxAnnuel

    // Getters et Setters
    public Integer getIdTypePret() { return idTypePret; }
    public void setIdTypePret(Integer idTypePret) { this.idTypePret = idTypePret; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getDureeMaxMois() { return dureeMaxMois; }
    public void setDureeMaxMois(Integer dureeMaxMois) { this.dureeMaxMois = dureeMaxMois; }

    public double getMontantMin() { return montantMin; }
    public void setMontantMin(double montantMin) { this.montantMin = montantMin; }

    public double getMontantMax() { return montantMax; }
    public void setMontantMax(double montantMax) { this.montantMax = montantMax; }

    public double getTauxAnnuel() { return tauxAnnuel; }
    public void setTauxAnnuel(double tauxAnnuel) { this.tauxAnnuel
     = tauxAnnuel; }
}