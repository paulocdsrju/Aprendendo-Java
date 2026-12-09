package teste;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Bem-vindo à calculadora");
            System.out.println("Digite o primeiro número: ");
            double primeiro = lerNumero(scanner);
            System.out.println("Digite o segundo número: ");
            double segundo = lerNumero(scanner);

            System.out.println("Escolha a operação (+, -, *, /): ");
            if (!scanner.hasNext()) {
                System.out.println("Erro: informe uma operação.");
                return;
            }

            double resultado;
            switch (scanner.next()) {
                case "+":
                    resultado = primeiro + segundo;
                    break;
                case "-":
                    resultado = primeiro - segundo;
                    break;
                case "*":
                    resultado = primeiro * segundo;
                    break;
                case "/":
                    if (segundo == 0) {
                        System.out.println("Erro: divisão por zero.");
                        return;
                    }
                    resultado = primeiro / segundo;
                    break;
                default:
                    System.out.println("Erro: operação inválida.");
                    return;
            }

            if (Double.isFinite(resultado)) {
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Erro: resultado fora do intervalo numérico.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static double lerNumero(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            throw new IllegalArgumentException("informe um número válido.");
        }
        double numero = scanner.nextDouble();
        if (!Double.isFinite(numero)) {
            throw new IllegalArgumentException("informe um número finito.");
        }
        return numero;
    }
}
