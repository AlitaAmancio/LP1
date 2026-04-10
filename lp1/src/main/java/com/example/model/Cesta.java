package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "cestas")
public class Cesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer capacidade;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "cesta_fruta",
            joinColumns = @JoinColumn(name = "cesta_id"),
            inverseJoinColumns = @JoinColumn(name = "fruta_id")
    )
    private List<Fruta> frutas = new ArrayList<>();

    public Cesta() {
    }

    public Cesta(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public Long getId() {
        return id;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public List<Fruta> getFrutas() {
        return Collections.unmodifiableList(frutas);
    }

    public void adicionar(Fruta fruta) {
        if (frutas.size() >= capacidade) {
            throw new IllegalStateException("A cesta ja atingiu a capacidade maxima.");
        }
        frutas.add(fruta);
    }

    public void remover(Fruta fruta) {
        if (fruta == null || fruta.getId() == null) {
            return;
        }
        frutas.removeIf(item -> item.getId() != null && item.getId().equals(fruta.getId()));
    }
}
