package com.banque.repositories;

import com.banque.entities.TauxInteret;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.time.LocalDateTime;
import jakarta.persistence.NoResultException;

@ApplicationScoped
public class TauxInteretRepository extends AbstractRepository<TauxInteret, Integer> {
    
    public TauxInteretRepository() {
        super(TauxInteret.class);
    }
    
    public List<TauxInteret> findByTypePret(Integer idTypePret) {
        TypedQuery<TauxInteret> query = entityManager.createQuery(
            "SELECT t FROM TauxInteret t WHERE t.typePret.idTypePret = :idTypePret", 
            TauxInteret.class);
        query.setParameter("idTypePret", idTypePret);
        return query.getResultList();
    }
    
    public List<TauxInteret> findActiveRates() {
        TypedQuery<TauxInteret> query = entityManager.createQuery(
            "SELECT t FROM TauxInteret t WHERE t.actif = true", 
            TauxInteret.class);
        return query.getResultList();
    }
    
    /**
     * Trouve le taux d'intérêt le plus récent pour un type de prêt donné,
     * actif à une date spécifique ou avant.
     * 
     * @param idTypePret ID du type de prêt
     * @param dateReference Date de référence
     * @return Le taux d'intérêt le plus récent ou null si aucun n'est trouvé
     */
    public TauxInteret findMostRecentRateForLoanType(Integer idTypePret, LocalDateTime dateReference) {
        try {
            TypedQuery<TauxInteret> query = entityManager.createQuery(
                "SELECT t FROM TauxInteret t " +
                "WHERE t.typePret.idTypePret = :idTypePret " +
                "AND t.actif = true " +
                "AND t.dateDebut <= :dateReference " +
                "ORDER BY t.dateDebut DESC", 
                TauxInteret.class);
            query.setParameter("idTypePret", idTypePret);
            query.setParameter("dateReference", dateReference);
            query.setMaxResults(1);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
