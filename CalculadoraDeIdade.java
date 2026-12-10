package teste;

import java.util.Scanner;

public class CalculadoraDeIdade {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite o ano atual: ");
            int anoAtual = lerAno(scanner);

            System.out.println("Digite o seu ano de nascimento: ");
            int anoNascimento = lerAno(scanner);
            if (anoNascimento > anoAtual) {
                System.out.println("Erro: o ano de nascimento não pode ser posterior ao ano atual.");
                return;
            }

            int idade = anoAtual - anoNascimento;
            System.out.println("Idade que você completa no ano informado: " + idade + " anos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static int lerAno(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            throw new IllegalArgumentException("informe um ano inteiro válido.");
        }
        int ano = scanner.nextInt();
        if (ano <= 0) {
            throw new IllegalArgumentException("o ano precisa ser positivo.");
        }
        return ano;
    }
}
