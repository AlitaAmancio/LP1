package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BANANA")
public class Banana extends Fruta {

    @Column
    private Double tamanho;

    @Column
    private String tipo;

    public Banana() {
    }

    public Banana(String nome, String cor, Double peso, Double tamanho, String tipo) {
        super(nome, cor, peso);
        this.tamanho = tamanho;
        this.tipo = tipo;
    }

    public Double getTamanho() {
        return tamanho;
    }

    public void setTamanho(Double tamanho) {
        this.tamanho = tamanho;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String descascar() {
        return "Banana descascada com sucesso.";
    }

    public String fazerVitamina() {
        return "Vitamina de banana pronta.";
    }
}
