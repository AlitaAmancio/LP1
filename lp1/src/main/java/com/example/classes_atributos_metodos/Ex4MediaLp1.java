package com.example.classes_atributos_metodos;

import java.util.Locale;
import java.util.Scanner;

public class Ex4MediaLp1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== EX 4 - Média de LP1 ===");
            System.out.print("Digite P1: ");
            double p1 = scanner.nextDouble();

            System.out.print("Digite E1: ");
            double e1 = scanner.nextDouble();

            System.out.print("Digite E2: ");
            double e2 = scanner.nextDouble();

            System.out.print("Digite X: ");
            double x = scanner.nextDouble();

            System.out.print("Digite SUB: ");
            double sub = scanner.nextDouble();

            System.out.print("Digite API: ");
            double api = scanner.nextDouble();

            System.out.print("Digite EXF: ");
            double exf = scanner.nextDouble();

            double base = (p1 * 0.5) + (e1 * 0.2) + (e2 * 0.3) + x + (sub * 0.15);
            double habilitaApi = base > 5.9 ? 1.0 : 0.0;
            double notaComApi = (base * 0.5) + (habilitaApi * api * 0.5);
            double mediaFinal = Math.max(notaComApi, exf);

            System.out.printf("Base calculada: %.2f%n", base);
            System.out.printf("Nota com API (se habilitada): %.2f%n", notaComApi);
            System.out.printf("Média final LP1: %.2f%n", mediaFinal);
        }
    }
}
