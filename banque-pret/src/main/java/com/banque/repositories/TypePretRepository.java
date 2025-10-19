package com.banque.repositories;

import com.banque.entities.TypePret;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TypePretRepository extends AbstractRepository<TypePret, Integer> {
    
    public TypePretRepository() {
        super(TypePret.class);
    }
}
