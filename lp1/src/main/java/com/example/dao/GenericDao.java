package com.example.dao;

import java.util.List;
import java.util.Optional;

public interface GenericDao<T> {
    T save(T entity);

    T update(T entity);

    Optional<T> findById(Long id);

    List<T> findAll();

    void deleteById(Long id);

    void delete(T entity);
}
