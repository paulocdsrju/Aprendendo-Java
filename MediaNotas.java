package teste;

import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Vamos calcular a média dos seus alunos?");
            System.out.println("Digite a primeira nota: ");
            double primeira = lerNota(scanner);
            System.out.println("Digite a segunda nota: ");
            double segunda = lerNota(scanner);
            System.out.println("Digite a terceira nota: ");
            double terceira = lerNota(scanner);

            double soma = primeira + segunda + terceira;
            double media;
            if (Double.isFinite(soma)) {
                media = soma / 3;
            } else {
                // Normaliza valores extremos para a soma não ultrapassar o intervalo de double.
                double escala = Math.max(Math.abs(primeira), Math.max(Math.abs(segunda), Math.abs(terceira)));
                media = ((primeira / escala + segunda / escala + terceira / escala) / 3) * escala;
            }

            System.out.println("A média dos seus alunos é: " + media);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static double lerNota(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            throw new IllegalArgumentException("informe uma nota numérica.");
        }
        double nota = scanner.nextDouble();
        if (!Double.isFinite(nota)) {
            throw new IllegalArgumentException("informe uma nota finita.");
        }
        return nota;
    }
}
