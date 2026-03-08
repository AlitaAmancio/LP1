package com.example.classes_atributos_metodos;

public class Ex3BalancoTrimestre {
    public static void main(String[] args) {
        double janeiro = 15_000;
        double fevereiro = 23_000;
        double marco = 17_000;

        double totalTrimestre = janeiro + fevereiro + marco;
        double mediaMensal = totalTrimestre / 3;

        System.out.println("=== EX 3 - Balanço do 1º Trimestre ===");
        System.out.printf("Despesa total no trimestre: R$ %.2f%n", totalTrimestre);
        System.out.printf("Média mensal de gastos: R$ %.2f%n", mediaMensal);
    }
}
