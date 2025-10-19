package com.banque.repository;

import com.banque.entities.Statut;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class StatutRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Statut save(Statut statut) {
        if (statut.getIdStatut() == null) {
            entityManager.persist(statut);
            return statut;
        } else {
            return entityManager.merge(statut);
        }
    }

    public Statut findById(Integer id) {
        return entityManager.find(Statut.class, id);
    }

    public Optional<Statut> findByIdOptional(Integer id) {
        return Optional.ofNullable(entityManager.find(Statut.class, id));
    }

    public List<Statut> findAll() {
        return entityManager.createQuery("SELECT s FROM Statut s", Statut.class)
                .getResultList();
    }

    public Statut findByNom(String nom) {
        try {
            return entityManager.createQuery(
                    "SELECT s FROM Statut s WHERE s.nom = :nom", Statut.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Optional<Statut> findByNomOptional(String nom) {
        try {
            Statut statut = entityManager.createQuery(
                    "SELECT s FROM Statut s WHERE s.nom = :nom", Statut.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
            return Optional.of(statut);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public void delete(Statut statut) {
        entityManager.remove(entityManager.contains(statut) ? statut : entityManager.merge(statut));
    }

    public void deleteById(Integer id) {
        Statut statut = findById(id);
        if (statut != null) {
            delete(statut);
        }
    }

    public boolean existsById(Integer id) {
        return findById(id) != null;
    }

    public Integer count() {
        return entityManager.createQuery("SELECT COUNT(s) FROM Statut s", Integer.class)
                .getSingleResult();
    }
}