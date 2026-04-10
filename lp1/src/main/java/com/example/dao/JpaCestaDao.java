package com.example.dao;

import java.util.List;
import java.util.Optional;

import com.example.config.JpaUtil;
import com.example.model.Cesta;

import jakarta.persistence.EntityManager;

public class JpaCestaDao extends JpaGenericDao<Cesta> implements CestaDao {

    public JpaCestaDao() {
        super(Cesta.class);
    }

    @Override
    public Optional<Cesta> findById(Long id) {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            Cesta cesta = em.createQuery(
                            "select distinct c from Cesta c left join fetch c.frutas where c.id = :id",
                            Cesta.class
                    )
                    .setParameter("id", id)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
            return Optional.ofNullable(cesta);
        }
    }

    @Override
    public List<Cesta> findAll() {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery(
                            "select distinct c from Cesta c left join fetch c.frutas order by c.id",
                            Cesta.class
                    )
                    .getResultList();
        }
    }
}
