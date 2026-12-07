package teste;

import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite a temperatura em Fahrenheit: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida: informe um número.");
                return;
            }

            double fahrenheit = scanner.nextDouble();
            if (!Double.isFinite(fahrenheit)) {
                System.out.println("Entrada inválida: informe um número finito.");
                return;
            }

            double celsius = (fahrenheit - 32) * (5.0 / 9.0);
            System.out.println("A temperatura em Celsius é: " + celsius);
        }
    }
}
