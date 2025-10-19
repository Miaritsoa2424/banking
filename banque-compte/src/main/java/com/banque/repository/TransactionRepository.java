package com.banque.repository;

import com.banque.entities.Transaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class TransactionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Transaction save(Transaction transaction) {
        if (transaction.getIdTransaction() == null) {
            entityManager.persist(transaction);
            return transaction;
        } else {
            return entityManager.merge(transaction);
        }
    }

    public Transaction findById(Integer id) {
        return entityManager.find(Transaction.class, id);
    }

    public List<Transaction> findAll() {
        return entityManager.createQuery("SELECT t FROM Transaction t", Transaction.class)
                .getResultList();
    }

    public List<Transaction> findByCompteId(Integer compteId) {
        return entityManager.createQuery(
                "SELECT t FROM Transaction t WHERE t.compte.idCompte = :compteId ORDER BY t.date DESC", Transaction.class)
                .setParameter("compteId", compteId)
                .getResultList();
    }

    public List<Transaction> findByCompteIdWithDetails(Integer compteId) {
        return entityManager.createQuery(
                "SELECT t FROM Transaction t " +
                "LEFT JOIN FETCH t.typeTransaction " +
                "LEFT JOIN FETCH t.compte " +
                "WHERE t.compte.idCompte = :compteId " +
                "ORDER BY t.date DESC", Transaction.class)
                .setParameter("compteId", compteId)
                .getResultList();
    }

    public List<Transaction> findByCompteIdWithDetails(Integer compteId, int limit) {
        return entityManager.createQuery(
                "SELECT DISTINCT t FROM Transaction t " +
                "JOIN FETCH t.typeTransaction " +
                "JOIN FETCH t.compte " +
                "WHERE t.compte.idCompte = :compteId " +
                "ORDER BY t.date DESC", Transaction.class)
                .setParameter("compteId", compteId)
                .setMaxResults(limit)
                .getResultList();
    }

    public void delete(Transaction transaction) {
        entityManager.remove(entityManager.contains(transaction) ? transaction : entityManager.merge(transaction));
    }

    public void deleteById(Integer id) {
        Transaction transaction = findById(id);
        if (transaction != null) {
            delete(transaction);
        }
    }

    public Integer countByCompteId(Integer compteId) {
        Long count = entityManager.createQuery(
                "SELECT COUNT(t) FROM Transaction t WHERE t.compte.idCompte = :compteId", Long.class)
                .setParameter("compteId", compteId)
                .getSingleResult();
        return count != null ? count.intValue() : 0;
    }

    public List<Transaction> findRecentTransactions(Integer limit) {
        return entityManager.createQuery(
                "SELECT t FROM Transaction t ORDER BY t.date DESC", Transaction.class)
                .setMaxResults(limit)
                .getResultList();
    }

    public double getTotalTransactionByTypeTransactionId(Integer compteId, Integer typeTransactionId) {
        Number result = (Number) entityManager.createQuery(
                "SELECT SUM(t.valeur) FROM Transaction t WHERE t.compte.idCompte = :compteId AND t.typeTransaction.idType = :typeTransactionId")
                .setParameter("compteId", compteId)
                .setParameter("typeTransactionId", typeTransactionId)
                .getSingleResult();
        return result != null ? result.doubleValue() : 0.0;
    }
}



