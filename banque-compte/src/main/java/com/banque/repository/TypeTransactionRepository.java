package com.banque.repository;

import com.banque.entities.TypeTransaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class TypeTransactionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public TypeTransaction save(TypeTransaction typeTransaction) {
        if (typeTransaction.getIdType() == null) {
            entityManager.persist(typeTransaction);
            return typeTransaction;
        } else {
            return entityManager.merge(typeTransaction);
        }
    }

    public TypeTransaction findById(Integer id) {
        return entityManager.find(TypeTransaction.class, id);
    }

    public Optional<TypeTransaction> findByIdOptional(Integer id) {
        return Optional.ofNullable(entityManager.find(TypeTransaction.class, id));
    }

    public List<TypeTransaction> findAll() {
        return entityManager.createQuery("SELECT t FROM TypeTransaction t", TypeTransaction.class)
                .getResultList();
    }

    public TypeTransaction findByNom(String nom) {
        try {
            return entityManager.createQuery(
                    "SELECT t FROM TypeTransaction t WHERE t.nom = :nom", TypeTransaction.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Optional<TypeTransaction> findByNomOptional(String nom) {
        try {
            TypeTransaction typeTransaction = entityManager.createQuery(
                    "SELECT t FROM TypeTransaction t WHERE t.nom = :nom", TypeTransaction.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
            return Optional.of(typeTransaction);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public void delete(TypeTransaction typeTransaction) {
        entityManager.remove(entityManager.contains(typeTransaction) ? typeTransaction : entityManager.merge(typeTransaction));
    }

    public void deleteById(Integer id) {
        TypeTransaction typeTransaction = findById(id);
        if (typeTransaction != null) {
            delete(typeTransaction);
        }
    }

    public boolean existsByNom(String nom) {
        Integer count = entityManager.createQuery(
                "SELECT COUNT(t) FROM TypeTransaction t WHERE t.nom = :nom", Integer.class)
                .setParameter("nom", nom)
                .getSingleResult();
        return count > 0;
    }

    public boolean existsById(Integer id) {
        return findById(id) != null;
    }

    public Integer count() {
        return entityManager.createQuery("SELECT COUNT(t) FROM TypeTransaction t", Integer.class)
                .getSingleResult();
    }

    public List<TypeTransaction> findByNomContaining(String keyword) {
        return entityManager.createQuery(
                "SELECT t FROM TypeTransaction t WHERE LOWER(t.nom) LIKE LOWER(:keyword)", TypeTransaction.class)
                .setParameter("keyword", "%" + keyword + "%")
                .getResultList();
    }
}