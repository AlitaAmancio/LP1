package com.example.dao;

import java.util.List;
import java.util.Optional;

import com.example.config.JpaUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public abstract class JpaGenericDao<T> implements GenericDao<T> {

    private final Class<T> entityClass;

    protected JpaGenericDao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public T save(T entity) {
        EntityTransaction tx = null;
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            em.persist(entity);
            tx.commit();
            return entity;
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    @Override
    public T update(T entity) {
        EntityTransaction tx = null;
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            T merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    @Override
    public Optional<T> findById(Long id) {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            return Optional.ofNullable(em.find(entityClass, id));
        }
    }

    @Override
    public List<T> findAll() {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("from " + entityClass.getSimpleName(), entityClass).getResultList();
        }
    }

    @Override
    public void deleteById(Long id) {
        EntityTransaction tx = null;
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    @Override
    public void delete(T entity) {
        EntityTransaction tx = null;
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            T managed = em.merge(entity);
            em.remove(managed);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }
}
