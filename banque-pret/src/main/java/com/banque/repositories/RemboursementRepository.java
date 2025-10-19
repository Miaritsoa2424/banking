package com.banque.repositories;

import com.banque.entities.Echeancier;
import com.banque.entities.Remboursement;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class RemboursementRepository extends AbstractRepository<Remboursement, Integer> {
    
    public RemboursementRepository() {
        super(Remboursement.class);
    }
    
    public List<Remboursement> findByEcheance(Integer idEcheance) {
        TypedQuery<Remboursement> query = entityManager.createQuery(
            "SELECT r FROM Remboursement r WHERE r.echeance.idEcheance = :idEcheance", 
            Remboursement.class);
        query.setParameter("idEcheance", idEcheance);
        return query.getResultList();
    }
    
    public List<Remboursement> findByEcheance(Echeancier echeance) {
        TypedQuery<Remboursement> query = entityManager.createQuery(
            "SELECT r FROM Remboursement r WHERE r.echeance = :echeance", 
            Remboursement.class);
        query.setParameter("echeance", echeance);
        return query.getResultList();
    }
    
    public List<Remboursement> findByPret(Integer idPret) {
        TypedQuery<Remboursement> query = entityManager.createQuery(
            "SELECT r FROM Remboursement r WHERE r.idPret = :idPret", 
            Remboursement.class);
        query.setParameter("idPret", idPret);
        return query.getResultList();
    }
    
    public Remboursement save(Remboursement remboursement) {
        if (remboursement.getIdRemboursement() == null) {
            entityManager.persist(remboursement);
            return remboursement;
        } else {
            return entityManager.merge(remboursement);
        }
    }
    
    public List<Remboursement> findByDateRange(LocalDateTime debut, LocalDateTime fin) {
        TypedQuery<Remboursement> query = entityManager.createQuery(
            "SELECT r FROM Remboursement r WHERE r.datePaiement BETWEEN :debut AND :fin", 
            Remboursement.class);
        query.setParameter("debut", debut);
        query.setParameter("fin", fin);
        return query.getResultList();
    }
}
