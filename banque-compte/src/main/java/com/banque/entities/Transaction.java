package com.banque.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Integer idTransaction;
    
    @Column(name = "valeur", nullable = false)
    private double valeur;
    
    @Column(name = "date_", nullable = false)
    private LocalDateTime date;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_type", nullable = false)
    private TypeTransaction typeTransaction;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_compte", nullable = false)
    private Compte compte;
    
    // Constructeurs
    public Transaction() {}
    
    public Transaction(double valeur, LocalDateTime date, TypeTransaction typeTransaction, Compte compte) {
        this.valeur = valeur;
        this.date = date;
        this.typeTransaction = typeTransaction;
        this.compte = compte;
    }
    
    // Getters et Setters
    public Integer getIdTransaction() {
        return idTransaction;
    }
    
    public void setIdTransaction(Integer idTransaction) {
        this.idTransaction = idTransaction;
    }
    
    public double getValeur() {
        return valeur;
    }
    
    public void setValeur(double valeur) {
        this.valeur = valeur;
    }
    
    public LocalDateTime getDate() {
        return date;
    }
    
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
    
    public TypeTransaction getTypeTransaction() {
        return typeTransaction;
    }
    
    public void setTypeTransaction(TypeTransaction typeTransaction) {
        this.typeTransaction = typeTransaction;
    }
    
    public Compte getCompte() {
        return compte;
    }
    
    public void setCompte(Compte compte) {
        this.compte = compte;
    }
}