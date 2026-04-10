package com.example.dao;

import java.util.List;

import com.example.config.JpaUtil;
import com.example.model.Fruta;

import jakarta.persistence.EntityManager;

public class JpaFrutaDao extends JpaGenericDao<Fruta> implements FrutaDao {

    public JpaFrutaDao() {
        super(Fruta.class);
    }

    @Override
    public List<Fruta> findByNome(String nome) {
        try (EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("select f from Fruta f where lower(f.nome) like lower(:nome)", Fruta.class)
                    .setParameter("nome", "%" + nome + "%")
                    .getResultList();
        }
    }
}
