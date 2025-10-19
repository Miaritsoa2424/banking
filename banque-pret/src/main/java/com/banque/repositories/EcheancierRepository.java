package com.banque.repositories;

import com.banque.entities.Echeancier;
import com.banque.entities.Pret;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class EcheancierRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    /**
     * Sauvegarde une échéance dans la base de données
     * @param echeance l'échéance à sauvegarder
     * @return l'échéance avec son ID généré
     */
    @Transactional
    public Echeancier save(Echeancier echeance) {
        if (echeance.getIdEcheance() == null) {
            entityManager.persist(echeance);
            return echeance;
        } else {
            return entityManager.merge(echeance);
        }
    }
    
    /**
     * Trouve une échéance par son ID
     * @param id l'identifiant de l'échéance à trouver
     * @return un Optional contenant l'échéance si trouvée
     */
    public Optional<Echeancier> findById(Integer id) {
        Echeancier echeance = entityManager.find(Echeancier.class, id);
        return Optional.ofNullable(echeance);
    }
    
    /**
     * Trouve toutes les échéances pour un prêt donné
     * @param pret le prêt dont on cherche les échéances
     * @return la liste des échéances pour ce prêt
     */
    public List<Echeancier> findByPret(Pret pret) {
        TypedQuery<Echeancier> query = entityManager.createQuery(
            "SELECT e FROM Echeancier e WHERE e.pret = :pret ORDER BY e.numeroEcheance", 
            Echeancier.class);
        query.setParameter("pret", pret);
        return query.getResultList();
    }
    
    /**
     * Trouve toutes les échéances pour un ID de prêt donné
     * @param idPret l'identifiant du prêt
     * @return la liste des échéances pour ce prêt
     */
    public List<Echeancier> findByPretId(Integer idPret) {
        TypedQuery<Echeancier> query = entityManager.createQuery(
            "SELECT e FROM Echeancier e WHERE e.pret.idPret = :idPret ORDER BY e.numeroEcheance", 
            Echeancier.class);
        query.setParameter("idPret", idPret);
        return query.getResultList();
    }
    
    /**
     * Trouve les prochaines échéances à venir
     * @param date date de référence
     * @return liste des échéances à venir après cette date
     */
    public List<Echeancier> findUpcomingEcheances(LocalDateTime date) {
        TypedQuery<Echeancier> query = entityManager.createQuery(
            "SELECT e FROM Echeancier e WHERE e.dateEcheance >= :date AND e.statut = :statut", 
            Echeancier.class);
        query.setParameter("date", date);
        query.setParameter("statut", Echeancier.StatutEcheance.en_attente);
        return query.getResultList();
    }
    
    /**
     * Trouve les échéances en retard
     * @param date date de référence
     * @return liste des échéances en retard avant cette date
     */
    public List<Echeancier> findLateEcheances(LocalDateTime date) {
        TypedQuery<Echeancier> query = entityManager.createQuery(
            "SELECT e FROM Echeancier e WHERE e.dateEcheance < :date AND e.statut = :statut", 
            Echeancier.class);
        query.setParameter("date", date);
        query.setParameter("statut", Echeancier.StatutEcheance.en_attente);
        return query.getResultList();
    }
    
    /**
     * Trouve la prochaine échéance non payée pour un prêt
     * @param idPret l'identifiant du prêt
     * @return l'échéance non payée la plus proche, ou null si toutes sont payées
     */
    public Echeancier findNextUnpaidByPretId(Integer idPret) {
        TypedQuery<Echeancier> query = entityManager.createQuery(
            "SELECT e FROM Echeancier e WHERE e.pret.idPret = :idPret AND e.statut = :statut " +
            "ORDER BY e.dateEcheance ASC", 
            Echeancier.class);
        query.setParameter("idPret", idPret);
        query.setParameter("statut", Echeancier.StatutEcheance.en_attente);
        query.setMaxResults(1);
        
        List<Echeancier> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    
    /**
     * Met à jour le statut d'une échéance
     * @param idEcheance l'ID de l'échéance à mettre à jour
     * @param statut le nouveau statut
     * @return true si l'échéance a été mise à jour avec succès
     */
    @Transactional
    public boolean updateStatut(Integer idEcheance, Echeancier.StatutEcheance statut) {
        Optional<Echeancier> echeanceOpt = findById(idEcheance);
        if (echeanceOpt.isPresent()) {
            Echeancier echeance = echeanceOpt.get();
            echeance.setStatut(statut);
            entityManager.merge(echeance);
            return true;
        }
        return false;
    }
    
    /**
     * Supprime une échéance
     * @param echeance l'échéance à supprimer
     */
    @Transactional
    public void delete(Echeancier echeance) {
        if (entityManager.contains(echeance)) {
            entityManager.remove(echeance);
        } else {
            entityManager.remove(entityManager.merge(echeance));
        }
    }
}
