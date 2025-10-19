package com.banque.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compte")
public class Compte {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compte")
    private Integer idCompte;
    
    @Column(name = "numero", nullable = false, unique = true)
    private Integer numero;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_utilisateur", nullable = false)
    private Utilisateur utilisateur;
    
    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();
    
    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private List<MouvementStatut> mouvementsStatut = new ArrayList<>();
    
    // Constructeurs
    public Compte() {}
    
    public Compte(Integer numero, Utilisateur utilisateur) {
        this.numero = numero;
        this.utilisateur = utilisateur;
    }
    
    // Getters et Setters
    public Integer getIdCompte() {
        return idCompte;
    }
    
    public void setIdCompte(Integer idCompte) {
        this.idCompte = idCompte;
    }
    
    public Integer getNumero() {
        return numero;
    }
    
    public void setNumero(Integer numero) {
        this.numero = numero;
    }
    
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
    
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
    
    public List<Transaction> getTransactions() {
        return transactions;
    }
    
    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
    
    public List<MouvementStatut> getMouvementsStatut() {
        return mouvementsStatut;
    }
    
    public void setMouvementsStatut(List<MouvementStatut> mouvementsStatut) {
        this.mouvementsStatut = mouvementsStatut;
    }
}