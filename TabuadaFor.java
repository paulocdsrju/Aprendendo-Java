package teste;

import java.util.Scanner;

public class TabuadaFor {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número inteiro para ver a tabuada: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida: informe um número inteiro.");
                return;
            }

            int numero = scanner.nextInt();
            System.out.println("Tabuada do " + numero + ":");
            for (int i = 1; i <= 10; i++) {
                long resultado = (long) numero * i;
                System.out.println(numero + " x " + i + " = " + resultado);
            }
        }
    }
}
