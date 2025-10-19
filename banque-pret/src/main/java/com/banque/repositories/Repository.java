package com.banque.repositories;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    T create(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    T update(T entity);
    boolean delete(ID id);
    boolean exists(ID id);
}
