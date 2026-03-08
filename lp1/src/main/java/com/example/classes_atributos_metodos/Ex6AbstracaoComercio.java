package com.example.classes_atributos_metodos;

public class Ex6AbstracaoComercio {
    public static void main(String[] args) {
        Comercio farmacia = new Farmacia("Farmácia Vida", "Centro");
        Comercio lojaRoupas = new LojaRoupas("Estilo Urbano", "Shopping");

        ItemComercial dipirona = new Medicamento("Dipirona", 12.50, true);
        ItemComercial camiseta = new Roupa("Camiseta Básica", 49.90, "M");

        System.out.println("=== EX 6 - Abstração de dois pontos de comércio ===");
        System.out.println(farmacia.abrir());
        System.out.println(farmacia.vender(dipirona));
        System.out.println(farmacia.fechar());

        System.out.println();

        System.out.println(lojaRoupas.abrir());
        System.out.println(lojaRoupas.vender(camiseta));
        System.out.println(lojaRoupas.fechar());
    }
}

abstract class Comercio {
    protected String nome;
    protected String localizacao;

    protected Comercio(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public String abrir() {
        return nome + " abriu em " + localizacao + ".";
    }

    public String fechar() {
        return nome + " encerrou as atividades de hoje.";
    }

    public abstract String vender(ItemComercial item);
}

class Farmacia extends Comercio {
    public Farmacia(String nome, String localizacao) {
        super(nome, localizacao);
    }

    @Override
    public String vender(ItemComercial item) {
        return "Farmácia vendeu: " + item.descricao();
    }
}

class LojaRoupas extends Comercio {
    public LojaRoupas(String nome, String localizacao) {
        super(nome, localizacao);
    }

    @Override
    public String vender(ItemComercial item) {
        return "Loja de roupas vendeu: " + item.descricao();
    }
}

abstract class ItemComercial {
    protected String nome;
    protected double preco;

    protected ItemComercial(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public abstract String descricao();
}

class Medicamento extends ItemComercial {
    private final boolean exigeReceita;

    public Medicamento(String nome, double preco, boolean exigeReceita) {
        super(nome, preco);
        this.exigeReceita = exigeReceita;
    }

    @Override
    public String descricao() {
        return nome + " (R$ " + String.format("%.2f", preco) + ") - Receita: " + (exigeReceita ? "sim" : "não");
    }
}

class Roupa extends ItemComercial {
    private final String tamanho;

    public Roupa(String nome, double preco, String tamanho) {
        super(nome, preco);
        this.tamanho = tamanho;
    }

    @Override
    public String descricao() {
        return nome + " (R$ " + String.format("%.2f", preco) + ") - Tamanho: " + tamanho;
    }
}
