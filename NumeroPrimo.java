package teste;

import java.util.Scanner;

public class NumeroPrimo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite um número inteiro positivo: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida: informe um número inteiro.");
                return;
            }

            int numero = scanner.nextInt();
            if (numero < 1) {
                System.out.println("Entrada inválida: informe um número inteiro positivo.");
                return;
            }

            System.out.println(numero + (ehPrimo(numero) ? " é primo." : " não é primo."));
        }
    }

    private static boolean ehPrimo(int numero) {
        if (numero < 2) return false;
        for (int divisor = 2; divisor <= numero / divisor; divisor++) {
            if (numero % divisor == 0) return false;
        }
        return true;
    }
}
