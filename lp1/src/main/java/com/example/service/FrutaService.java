package com.example.service;

import com.example.dao.FrutaDao;
import com.example.dao.JpaFrutaDao;
import com.example.model.Fruta;

import java.util.List;
import java.util.Optional;

public class FrutaService {

    private final FrutaDao frutaDao;

    public FrutaService() {
        this(new JpaFrutaDao());
    }

    public FrutaService(FrutaDao frutaDao) {
        this.frutaDao = frutaDao;
    }

    public Fruta criar(Fruta fruta) {
        return frutaDao.save(fruta);
    }

    public Fruta atualizar(Fruta fruta) {
        return frutaDao.update(fruta);
    }

    public Optional<Fruta> buscarPorId(Long id) {
        return frutaDao.findById(id);
    }

    public List<Fruta> listarTodas() {
        return frutaDao.findAll();
    }

    public List<Fruta> buscarPorNome(String nome) {
        return frutaDao.findByNome(nome);
    }

    public void removerPorId(Long id) {
        frutaDao.deleteById(id);
    }
}
