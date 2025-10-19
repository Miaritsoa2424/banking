package com.banque.repositories;

import com.banque.entities.HistoriqueStatutPret;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;

@ApplicationScoped
public class HistoriqueStatutPretRepository extends AbstractRepository<HistoriqueStatutPret, Integer> {
    
    public HistoriqueStatutPretRepository() {
        super(HistoriqueStatutPret.class);
    }
    
    public List<HistoriqueStatutPret> findByPret(Integer idPret) {
        TypedQuery<HistoriqueStatutPret> query = entityManager.createQuery(
            "SELECT h FROM HistoriqueStatutPret h WHERE h.pret.idPret = :idPret ORDER BY h.dateChangement DESC", 
            HistoriqueStatutPret.class);
        query.setParameter("idPret", idPret);
        return query.getResultList();
    }
    
    /**
     * Trouve le statut le plus récent d'un prêt spécifique
     * @param idPret l'identifiant du prêt
     * @return l'historique du statut le plus récent ou null si aucun n'est trouvé
     */
    public HistoriqueStatutPret findMostRecentByPret(Integer idPret) {
        TypedQuery<HistoriqueStatutPret> query = entityManager.createQuery(
            "SELECT h FROM HistoriqueStatutPret h WHERE h.pret.idPret = :idPret ORDER BY h.dateChangement DESC", 
            HistoriqueStatutPret.class);
        query.setParameter("idPret", idPret);
        query.setMaxResults(1);
        List<HistoriqueStatutPret> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    
    /**
     * Sauvegarde un historique de statut de prêt
     * @param historiqueStatutPret l'historique à sauvegarder
     * @return l'historique sauvegardé avec son ID généré
     */
    public HistoriqueStatutPret save(HistoriqueStatutPret historiqueStatutPret) {
        if (historiqueStatutPret.getIdHistorique() == null) {
            entityManager.persist(historiqueStatutPret);
            return historiqueStatutPret;
        } else {
            return entityManager.merge(historiqueStatutPret);
        }
    }
}
