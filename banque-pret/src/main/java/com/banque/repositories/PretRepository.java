package com.banque.repositories;

import com.banque.entities.Pret;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PretRepository extends AbstractRepository<Pret, Integer> {
    
    public PretRepository() {
        super(Pret.class);
    }
    
    public List<Pret> findByClient(Integer idClient) {
        TypedQuery<Pret> query = entityManager.createQuery(
            "SELECT p FROM Pret p WHERE p.idClient = :idClient", 
            Pret.class);
        query.setParameter("idClient", idClient);
        return query.getResultList();
    }
    
    public Optional<Pret> findByNumeroPret(Integer numeroPret) {
        TypedQuery<Pret> query = entityManager.createQuery(
            "SELECT p FROM Pret p WHERE p.numeroPret = :numeroPret", 
            Pret.class);
        query.setParameter("numeroPret", numeroPret);
        List<Pret> results = query.getResultList();
        
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    public Pret save(Pret pret) {
        
        if (pret.getIdPret() == null) {
            entityManager.persist(pret);
            return pret;
        } else {
            return entityManager.merge(pret);
        }
    }
}
