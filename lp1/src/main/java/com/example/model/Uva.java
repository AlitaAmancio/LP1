package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("UVA")
public class Uva extends Fruta {

    @Column
    private String variedade;

    @Column
    private Boolean semSemente;

    public Uva() {
    }

    public Uva(String nome, String cor, Double peso, String variedade, Boolean semSemente) {
        super(nome, cor, peso);
        this.variedade = variedade;
        this.semSemente = semSemente;
    }

    public String getVariedade() {
        return variedade;
    }

    public void setVariedade(String variedade) {
        this.variedade = variedade;
    }

    public Boolean getSemSemente() {
        return semSemente;
    }

    public void setSemSemente(Boolean semSemente) {
        this.semSemente = semSemente;
    }

    public String fazerSuco() {
        return "Suco de uva preparado.";
    }
}
