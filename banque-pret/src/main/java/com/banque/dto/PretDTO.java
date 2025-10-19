package com.banque.dto;

import java.io.Serializable;

public class PretDTO implements Serializable{
    private Integer idPret;
    private Integer idClient;
    private Integer idTypePret;
    private double montant;
    private Integer dureeMois;
    private String statut;
    private double tauxAnnuel;

    // Getters et Setters
    public Integer getIdPret() { return idPret; }
    public void setIdPret(Integer idPret) { this.idPret = idPret; }

    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }

    public Integer getIdTypePret() { return idTypePret; }
    public void setIdTypePret(Integer idTypePret) { this.idTypePret = idTypePret; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Integer getDureeMois() { return dureeMois; }
    public void setDureeMois(Integer dureeMois) { this.dureeMois = dureeMois; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public double getTauxAnnuel() { return tauxAnnuel; }
    public void setTauxAnnuel(double tauxAnnuel) { this.tauxAnnuel = tauxAnnuel; }
}
