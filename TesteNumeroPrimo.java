package teste;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class TesteNumeroPrimo {
    public static void main(String[] args) {
        verificar("1", "1 não é primo.");
        verificar("2", "2 é primo.");
        verificar("49", "49 não é primo.");
        verificar("2147483647", "2147483647 é primo.");
        verificar("2147483648", "Entrada inválida: informe um número inteiro.");
        verificar("0", "Entrada inválida: informe um número inteiro positivo.");
        verificar("", "Entrada inválida: informe um número inteiro.");
        System.out.println("7 fluxos de número primo aprovados.");
    }

    private static void verificar(String dados, String esperado) {
        InputStream entrada = System.in;
        PrintStream saida = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(dados.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captura);
            NumeroPrimo.main(new String[0]);
        } finally {
            System.setIn(entrada);
            System.setOut(saida);
        }
        if (!buffer.toString(StandardCharsets.UTF_8).lines().anyMatch(esperado::equals)) {
            throw new AssertionError("Saída esperada não encontrada para a entrada: " + dados);
        }
    }
}
