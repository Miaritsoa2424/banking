package com.banque.repository;

import com.banque.entities.MouvementStatut;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class MvtStatutRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public MouvementStatut save(MouvementStatut mouvementStatut) {
        if (mouvementStatut.getIdMvtStatut() == null) {
            entityManager.persist(mouvementStatut);
            return mouvementStatut;
        } else {
            return entityManager.merge(mouvementStatut);
        }
    }

    public MouvementStatut findById(Integer id) {
        return entityManager.find(MouvementStatut.class, id);
    }

    public List<MouvementStatut> findAll() {
        return entityManager.createQuery("SELECT m FROM MouvementStatut m", MouvementStatut.class)
                .getResultList();
    }

    public List<MouvementStatut> findByCompteId(Integer compteId) {
        return entityManager.createQuery(
                "SELECT m FROM MouvementStatut m WHERE m.compte.idCompte = :compteId", MouvementStatut.class)
                .setParameter("compteId", compteId)
                .getResultList();
    }

    public void delete(MouvementStatut mouvementStatut) {
        entityManager.remove(entityManager.contains(mouvementStatut) ? mouvementStatut : entityManager.merge(mouvementStatut));
    }

    public void deleteById(Integer id) {
        MouvementStatut mouvementStatut = findById(id);
        if (mouvementStatut != null) {
            delete(mouvementStatut);
        }
    }
}