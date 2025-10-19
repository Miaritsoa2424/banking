package com.banque.repository;

import com.banque.entities.Utilisateur;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class UtilisateurRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Utilisateur save(Utilisateur utilisateur) {
        if (utilisateur.getIdUtilisateur() == null) {
            entityManager.persist(utilisateur);
            return utilisateur;
        } else {
            return entityManager.merge(utilisateur);
        }
    }

    public Utilisateur findById(Integer id) {
        return entityManager.find(Utilisateur.class, id);
    }

    public Optional<Utilisateur> findByIdOptional(Integer id) {
        return Optional.ofNullable(entityManager.find(Utilisateur.class, id));
    }

    public List<Utilisateur> findAll() {
        return entityManager.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class)
                .getResultList();
    }

    public Utilisateur findByNom(String nom) {
        try {
            return entityManager.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.nom = :nom", Utilisateur.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Optional<Utilisateur> findByNomOptional(String nom) {
        try {
            Utilisateur utilisateur = entityManager.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.nom = :nom", Utilisateur.class)
                    .setParameter("nom", nom)
                    .getSingleResult();
            return Optional.of(utilisateur);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public Utilisateur findByNomAndMotDePasse(String nom, String motDePasse) {
        try {
            return entityManager.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.nom = :nom AND u.motDePasse = :motDePasse", Utilisateur.class)
                    .setParameter("nom", nom)
                    .setParameter("motDePasse", motDePasse)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Optional<Utilisateur> findByNomAndMotDePasseOptional(String nom, String motDePasse) {
        try {
            Utilisateur utilisateur = entityManager.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.nom = :nom AND u.motDePasse = :motDePasse", Utilisateur.class)
                    .setParameter("nom", nom)
                    .setParameter("motDePasse", motDePasse)
                    .getSingleResult();
            return Optional.of(utilisateur);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public void delete(Utilisateur utilisateur) {
        entityManager.remove(entityManager.contains(utilisateur) ? utilisateur : entityManager.merge(utilisateur));
    }

    public void deleteById(Integer id) {
        Utilisateur utilisateur = findById(id);
        if (utilisateur != null) {
            delete(utilisateur);
        }
    }

    public boolean existsByNom(String nom) {
        Integer count = entityManager.createQuery(
                "SELECT COUNT(u) FROM Utilisateur u WHERE u.nom = :nom", Integer.class)
                .setParameter("nom", nom)
                .getSingleResult();
        return count > 0;
    }

    public boolean existsById(Integer id) {
        return findById(id) != null;
    }

    public Integer count() {
        return entityManager.createQuery("SELECT COUNT(u) FROM Utilisateur u", Integer.class)
                .getSingleResult();
    }

    public Utilisateur findByIdWithComptes(Integer id) {
        try {
            return entityManager.createQuery(
                    "SELECT u FROM Utilisateur u LEFT JOIN FETCH u.comptes WHERE u.idUtilisateur = :id", Utilisateur.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}