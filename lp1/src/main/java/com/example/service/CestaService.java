package com.example.service;

import com.example.dao.CestaDao;
import com.example.dao.FrutaDao;
import com.example.dao.JpaCestaDao;
import com.example.dao.JpaFrutaDao;
import com.example.model.Cesta;
import com.example.model.Fruta;

import java.util.List;
import java.util.Optional;

public class CestaService {

    private final CestaDao cestaDao;
    private final FrutaDao frutaDao;

    public CestaService() {
        this(new JpaCestaDao(), new JpaFrutaDao());
    }

    public CestaService(CestaDao cestaDao, FrutaDao frutaDao) {
        this.cestaDao = cestaDao;
        this.frutaDao = frutaDao;
    }

    public Cesta criar(Integer capacidade) {
        return cestaDao.save(new Cesta(capacidade));
    }

    public Optional<Cesta> buscarPorId(Long id) {
        return cestaDao.findById(id);
    }

    public List<Cesta> listarTodas() {
        return cestaDao.findAll();
    }

    public Cesta atualizar(Cesta cesta) {
        return cestaDao.update(cesta);
    }

    public void remover(Long id) {
        cestaDao.deleteById(id);
    }

    public Cesta adicionarFruta(Long cestaId, Long frutaId) {
        Cesta cesta = cestaDao.findById(cestaId)
                .orElseThrow(() -> new IllegalArgumentException("Cesta nao encontrada: " + cestaId));

        Fruta fruta = frutaDao.findById(frutaId)
                .orElseThrow(() -> new IllegalArgumentException("Fruta nao encontrada: " + frutaId));

        cesta.adicionar(fruta);
        return cestaDao.update(cesta);
    }

    public Cesta removerFruta(Long cestaId, Long frutaId) {
        Cesta cesta = cestaDao.findById(cestaId)
                .orElseThrow(() -> new IllegalArgumentException("Cesta nao encontrada: " + cestaId));

        Fruta fruta = frutaDao.findById(frutaId)
                .orElseThrow(() -> new IllegalArgumentException("Fruta nao encontrada: " + frutaId));

        cesta.remover(fruta);
        return cestaDao.update(cesta);
    }
}
