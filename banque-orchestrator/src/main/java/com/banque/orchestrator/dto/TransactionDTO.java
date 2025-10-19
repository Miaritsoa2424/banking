package com.banque.orchestrator.dto;


import java.io.Serializable;
import java.util.Date;

public class TransactionDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer idTransaction;
    private Integer numeroCompte;
    private String typeTransactionLibelle;
    private double valeur;
    private Date date;

    public TransactionDTO() {
    }

    public TransactionDTO(Integer idTransaction, Integer numeroCompte, String typeTransactionLibelle, double valeur, Date date) {
        this.idTransaction = idTransaction;
        this.numeroCompte = numeroCompte;
        this.typeTransactionLibelle = typeTransactionLibelle;
        this.valeur = valeur;
        this.date = date;
    }

    public Integer getIdTransaction() {
        return idTransaction;
    }

    public void setIdTransaction(Integer idTransaction) {
        this.idTransaction = idTransaction;
    }

    public Integer getCompteId() {
        return numeroCompte;
    }

    public void setCompteId(Integer numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public Integer getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(Integer numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getTypeTransactionLibelle() {
        return typeTransactionLibelle;
    }

    public void setTypeTransactionLibelle(String typeTransactionLibelle) {
        this.typeTransactionLibelle = typeTransactionLibelle;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
