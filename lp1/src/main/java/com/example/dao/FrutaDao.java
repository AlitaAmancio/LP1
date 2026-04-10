package com.example.dao;

import com.example.model.Fruta;

import java.util.List;

public interface FrutaDao extends GenericDao<Fruta> {
    List<Fruta> findByNome(String nome);
}
