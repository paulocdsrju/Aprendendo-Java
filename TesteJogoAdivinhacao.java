package teste;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TesteJogoAdivinhacao {
    public static void main(String[] args) {
        contem(jogar("42\n", 42), "acertou em 1 tentativa.");
        String resultado = jogar("10\n90\n42\n", 42);
        contem(resultado, "maior que 10");
        contem(resultado, "menor que 90");
        contem(resultado, "acertou em 3 tentativas.");
        String invalidos = jogar("abc\n2147483648\n0\n101\n1\n", 1);
        String aviso = "Informe um número inteiro de 1 a 100.";
        if (invalidos.lines().filter(linha -> linha.endsWith(aviso)).count() != 4) {
            throw new AssertionError("Cada palpite inválido deve gerar um aviso.");
        }
        contem(invalidos, "acertou em 1 tentativa.");
        contem(jogar("100\n", 100), "acertou em 1 tentativa.");
        String interrompido = jogar("10\n", 42);
        contem(interrompido, "maior que 10");
        if (interrompido.contains("Você acertou")) {
            throw new AssertionError("Encerrar a entrada não deve contar como vitória.");
        }
        System.out.println("5 fluxos de adivinhação aprovados.");
    }

    private static String jogar(String entrada, int numero) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(entrada);
             PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(captura);
            JogoAdivinhacao.jogar(scanner, numero);
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void contem(String saida, String trecho) {
        if (!saida.contains(trecho)) {
            throw new AssertionError("Saída esperada não encontrada: " + trecho);
        }
    }
}
