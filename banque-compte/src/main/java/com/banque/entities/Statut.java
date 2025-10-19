package com.banque.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "statut")
public class Statut {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_statut")
    private Integer idStatut;
    
    @Column(name = "nom", nullable = false, length = 50)
    private String nom;
    
    @OneToMany(mappedBy = "statut", cascade = CascadeType.ALL)
    private List<MouvementStatut> mouvementsStatut = new ArrayList<>();
    
    // Constructeurs
    public Statut() {}
    
    public Statut(String nom) {
        this.nom = nom;
    }
    
    // Getters et Setters
    public Integer getIdStatut() {
        return idStatut;
    }
    
    public void setIdStatut(Integer idStatut) {
        this.idStatut = idStatut;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public List<MouvementStatut> getMouvementsStatut() {
        return mouvementsStatut;
    }
    
    public void setMouvementsStatut(List<MouvementStatut> mouvementsStatut) {
        this.mouvementsStatut = mouvementsStatut;
    }
}