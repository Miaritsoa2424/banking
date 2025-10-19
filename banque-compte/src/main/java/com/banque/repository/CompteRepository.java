package com.banque.repository;

import com.banque.entities.Compte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class CompteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Compte save(Compte compte) {
        if (compte.getIdCompte() == null) {
            entityManager.persist(compte);
            return compte;
        } else {
            return entityManager.merge(compte);
        }
    }

    public Optional<Compte> findById(Integer id) {
        return Optional.ofNullable(entityManager.find(Compte.class, id));
    }

    public Compte findByNumero(Integer numero) {
        return entityManager.createQuery(
            "SELECT c FROM Compte c WHERE c.numero = :numero", Compte.class)
            .setParameter("numero", numero)
            .getResultStream()
            .findFirst()
            .orElse(null);
    }

    public List<Compte> findAll() {
        return entityManager.createQuery("SELECT c FROM Compte c", Compte.class)
            .getResultList();
    }

    public void delete(Compte compte) {
        entityManager.remove(entityManager.contains(compte) ? compte : entityManager.merge(compte));
    }
}