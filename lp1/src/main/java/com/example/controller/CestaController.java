package com.example.controller;

import com.example.model.Cesta;
import com.example.service.CestaService;

import java.util.List;
import java.util.Optional;

public class CestaController {

    private final CestaService cestaService;

    public CestaController() {
        this(new CestaService());
    }

    public CestaController(CestaService cestaService) {
        this.cestaService = cestaService;
    }

    public Cesta criar(Integer capacidade) {
        return cestaService.criar(capacidade);
    }

    public Optional<Cesta> buscarPorId(Long id) {
        return cestaService.buscarPorId(id);
    }

    public List<Cesta> listarTodas() {
        return cestaService.listarTodas();
    }

    public Cesta atualizar(Cesta cesta) {
        return cestaService.atualizar(cesta);
    }

    public void remover(Long id) {
        cestaService.remover(id);
    }

    public Cesta adicionarFruta(Long cestaId, Long frutaId) {
        return cestaService.adicionarFruta(cestaId, frutaId);
    }

    public Cesta removerFruta(Long cestaId, Long frutaId) {
        return cestaService.removerFruta(cestaId, frutaId);
    }
}
