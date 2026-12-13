package teste;

import java.util.Scanner;

public class SomaDoisNumeros {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite o primeiro número inteiro: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida: informe um inteiro para o primeiro número.");
                return;
            }
            int primeiroNumero = scanner.nextInt();

            System.out.println("Digite o segundo número inteiro: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida: informe um inteiro para o segundo número.");
                return;
            }
            int segundoNumero = scanner.nextInt();

            long resultado = (long) primeiroNumero + segundoNumero;
            System.out.println("Esse é o resultado da soma: " + resultado);
        }
    }
}
