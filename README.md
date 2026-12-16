<div align="center">

# Java | Laboratório de exercícios

**Lógica de programação, algoritmos e aplicações de console**

![Java](https://img.shields.io/badge/Linguagem-Java-E76F00?style=flat-square) ![Prática](https://img.shields.io/badge/Foco-Algoritmos-2563EB?style=flat-square) ![Educacional](https://img.shields.io/badge/Tipo-Educacional-334155?style=flat-square)

</div>

---

## Visão geral

Coleção de programas desenvolvidos durante meus estudos iniciais de programação. Cada exercício explora um problema específico e permite praticar os fundamentos da linguagem Java de forma independente.

## Catálogo de exercícios

| Exercício | Conceito principal |
| :--- | :--- |
| [Calculadora](Calculadora.java) | Operações básicas e seleção por `switch`. |
| [Calculadora avançada](CalculadoraAvancada.java) | Potência, raiz quadrada, repetição e tratamento de operações inválidas. |
| [Calculadora de idade](CalculadoraDeIdade.java) | Diferença entre anos. |
| [Jogo de adivinhação](JogoAdivinhacao.java) | Números aleatórios, laços e tentativas. |
| [Média de notas](MediaNotas.java) | Média aritmética de três valores. |
| [Número primo](NumeroPrimo.java) | Condições, divisibilidade e laços. |
| [Soma de dois números](SomaDoisNumeros.java) | Entrada de dados e operações aritméticas. |
| [Tabuada](TabuadaFor.java) | Estrutura de repetição `for`. |
| [Olá, Java](olamundo.java) | Saída de dados e variáveis. |
| [Temperatura](Temperatura.java) | Conversão de Fahrenheit para Celsius. |
| [Conversor de temperatura](ConversorTemperatura.java) | Classe inicial ainda sem implementação. |

## Como executar

Instale um JDK e verifique sua disponibilidade com `java -version` e `javac -version`.

```bash
git clone https://github.com/paulocdsrju/Aprendendo-Java.git
cd Aprendendo-Java
javac -encoding UTF-8 -d out Calculadora.java
java -cp out teste.Calculadora
```

Os arquivos utilizam o pacote `teste`. A opção `-d out` organiza as classes compiladas na pasta de saída. Para executar outro exercício, substitua o nome do arquivo e da classe no exemplo.

## Exemplo: conversão de temperatura

```bash
javac -encoding UTF-8 -d out Temperatura.java
java -cp out teste.Temperatura
```

Valores de referência: 32 °F = 0 °C, 212 °F = 100 °C e -40 °F = -40 °C.

## Testes do jogo de adivinhação

```bash
javac -encoding UTF-8 -d out JogoAdivinhacao.java TesteJogoAdivinhacao.java
java -cp out teste.TesteJogoAdivinhacao
```

Os testes usam alvos fixos para verificar as dicas, a contagem de tentativas, os limites e o encerramento sem acerto.

## Testes do verificador de números primos

```bash
javac -encoding UTF-8 -d out NumeroPrimo.java TesteNumeroPrimo.java
java -cp out teste.TesteNumeroPrimo
```

Os testes incluem 1, o menor primo, um quadrado perfeito, os limites do tipo inteiro e uma entrada vazia.

## Organização e evolução

O arquivo `.gitignore` evita incluir novos arquivos `.class` e a pasta `out/` em commits. Os binários já versionados foram preservados.

O código original é mantido como registro do aprendizado. Algumas classes compiladas (`.class`) fazem parte do histórico. O import inválido em `Temperatura` foi corrigido. O arquivo `ConversorTemperatura` ainda é um esqueleto sem método principal; compile e execute as classes com método principal individualmente.

- [ ] Revisar e padronizar os códigos.
- [x] Corrigir o import inválido em `Temperatura`.
- [ ] Implementar a classe `ConversorTemperatura`.
- [ ] Organizar os fontes em uma estrutura de pacotes.
- [ ] Adicionar validações e testes automatizados.

## Projetos relacionados

Confira [Java | Primeiros passos](https://github.com/paulocdsrju/aprendendo_java) para acompanhar os exercícios iniciais.

---

<div align="center">

Desenvolvido por [Paulo César](https://github.com/paulocdsrju) · Portfólio de estudos e projetos

</div>
