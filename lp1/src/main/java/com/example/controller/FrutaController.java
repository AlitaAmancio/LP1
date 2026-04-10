package com.example.controller;

import com.example.model.Banana;
import com.example.model.Fruta;
import com.example.model.Uva;
import com.example.service.FrutaService;

import java.util.List;
import java.util.Optional;

public class FrutaController {

    private final FrutaService frutaService;

    public FrutaController() {
        this(new FrutaService());
    }

    public FrutaController(FrutaService frutaService) {
        this.frutaService = frutaService;
    }

    public Fruta criarBanana(String nome, String cor, Double peso, Double tamanho, String tipo) {
        Banana banana = new Banana(nome, cor, peso, tamanho, tipo);
        return frutaService.criar(banana);
    }

    public Fruta criarUva(String nome, String cor, Double peso, String variedade, Boolean semSemente) {
        Uva uva = new Uva(nome, cor, peso, variedade, semSemente);
        return frutaService.criar(uva);
    }

    public Optional<Fruta> buscarPorId(Long id) {
        return frutaService.buscarPorId(id);
    }

    public List<Fruta> listarTodas() {
        return frutaService.listarTodas();
    }

    public List<Fruta> buscarPorNome(String nome) {
        return frutaService.buscarPorNome(nome);
    }

    public Fruta atualizar(Fruta fruta) {
        return frutaService.atualizar(fruta);
    }

    public void remover(Long id) {
        frutaService.removerPorId(id);
    }
}
