package com.banque.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "type_transaction")
public class TypeTransaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_type")
    private Integer idType;
    
    @Column(name = "nom", nullable = false, length = 50)
    private String nom;
    
    @OneToMany(mappedBy = "typeTransaction", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();
    
    // Constructeurs
    public TypeTransaction() {}
    
    public TypeTransaction(String nom) {
        this.nom = nom;
    }
    
    // Getters et Setters
    public Integer getIdType() {
        return idType;
    }
    
    public void setIdType(Integer idType) {
        this.idType = idType;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public List<Transaction> getTransactions() {
        return transactions;
    }
    
    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}