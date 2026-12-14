package teste;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        int numero = new Random().nextInt(100) + 1;
        try (Scanner scanner = new Scanner(System.in)) {
            jogar(scanner, numero);
        }
    }

    static void jogar(Scanner scanner, int numero) {
        System.out.println("Bem-vindo ao Jogo de Adivinhação");
        System.out.println("Tente adivinhar o número entre 1 e 100.");

        int tentativas = 0;
        while (true) {
            System.out.print("Digite o seu palpite: ");
            if (!scanner.hasNextLine()) return;

            int palpite;
            try {
                palpite = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Informe um número inteiro de 1 a 100.");
                continue;
            }
            if (palpite < 1 || palpite > 100) {
                System.out.println("Informe um número inteiro de 1 a 100.");
                continue;
            }
            tentativas++;

            if (palpite == numero) {
                String unidade = tentativas == 1 ? "tentativa" : "tentativas";
                System.out.printf("Parabéns! Você acertou em %d %s.%n", tentativas, unidade);
                return;
            }
            System.out.println("O número é " + (palpite < numero ? "maior" : "menor") + " que " + palpite + ".");
        }
    }
}
