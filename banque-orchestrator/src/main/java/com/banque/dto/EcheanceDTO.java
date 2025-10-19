package com.banque.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class EcheanceDTO implements Serializable{
    // Attributs correspondant aux colonnes de la table Echeancier
    private Integer idEcheance;
    private Integer idPret;
    private Integer numeroEcheance;
    private LocalDateTime dateEcheance; // Changed from String to LocalDateTime
    private double montantEcheance;
    private double capital;
    private double interet;
    private double capitalRestant;
    private String statut;
    private LocalDateTime createdAt; // Changed from String to LocalDateTime

    // Getters et Setters
    public Integer getIdEcheance() {
        return idEcheance;
    }

    public void setIdEcheance(Integer idEcheance) {
        this.idEcheance = idEcheance;
    }

    public Integer getIdPret() {
        return idPret;
    }

    public void setIdPret(Integer idPret) {
        this.idPret = idPret;
    }

    public Integer getNumeroEcheance() {
        return numeroEcheance;
    }

    public void setNumeroEcheance(Integer numeroEcheance) {
        this.numeroEcheance = numeroEcheance;
    }

    public LocalDateTime getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDateTime dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public double getMontantEcheance() {
        return montantEcheance;
    }

    public void setMontantEcheance(double montantEcheance) {
        this.montantEcheance = montantEcheance;
    }

    public double getCapital() {
        return capital;
    }

    public void setCapital(double capital) {
        this.capital = capital;
    }

    public double getInteret() {
        return interet;
    }

    public void setInteret(double interet) {
        this.interet = interet;
    }

    public double getCapitalRestant() {
        return capitalRestant;
    }

    public void setCapitalRestant(double capitalRestant) {
        this.capitalRestant = capitalRestant;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
