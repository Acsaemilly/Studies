
package semester2026_2.NumericalMethods;

import java.util.Locale;
import java.util.function.DoubleUnaryOperator;

public class TesteIntegracaoNumerica {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        // Cria o objeto responsável pelos cálculos.
        IntegracaoNumerica integracao = new IntegracaoNumerica();

        /*
         VALORES PRINCIPAIS
         * f = função que será integrada.
         * a = limite inferior.
         * b = limite superior.
         * n = quantidade de subintervalos.
         * exato = valor exato da integral, caso seja conhecido.

         Para trocar a função, alguns exemplos:
         x -> 1 / (1 + x * x)  = 1/(1+x²)
         x -> Math.exp(x)      = eˣ
         x -> Math.log(x)      = ln(x)
         x -> Math.pow(x, 3)   = x³
         x -> Math.sin(x)      = sen(x)

         ATENÇÃO:
         Para Simpson 1/3 repetido, n precisa ser par.
         Para Simpson 3/8 repetido, n precisa ser múltiplo de 3.
         */

        DoubleUnaryOperator f = x -> Math.exp(x); // valor dentro da integral

        double a = 1;
        double b = 2;
        int n = 6;
        double exato = 2 * Math.log(2) - 1; // valor derivado

        // MENU 1 - SOMA DE RIEMANNN
        cabecalho("MENU 1 - SOMA DE RIEMANN");

        /*
         somaRiemann(f, a, b, n, t)
         t = 0.0 -> esquerda
         t = 0.5 -> ponto médio
         t = 1.0 -> direita
         */

        double riemannEsquerda = integracao.somaRiemann(f, a, b, n, 0.0);
        double riemannMeio = integracao.somaRiemann(f, a, b, n, 0.5);
        double riemannDireita = integracao.somaRiemann(f, a, b, n, 1.0);

        System.out.println("Soma de Riemann pela esquerda : " + formatar(riemannEsquerda));
        System.out.println("Soma de Riemann pelo meio     : " + formatar(riemannMeio));
        System.out.println("Soma de Riemann pela direita  : " + formatar(riemannDireita));

        // MENU 2 - REGRA DO TRAPÉZIO
        cabecalho("MENU 2 - REGRA DO TRAPÉZIO");

        /*
         trapezioSimples(f, a, b)
         Utiliza somente um trapézio.
         trapezioRepetida(f, a, b, n)
         Divide o intervalo em n subintervalos.
         */

        double trapezioSimples = integracao.trapezioSimples(f, a, b);
        double trapezioRepetido = integracao.trapezioRepetida(f, a, b, n);

        System.out.println("Trapézio simples   : " + formatar(trapezioSimples));
        System.out.println("Trapézio repetido  : " + formatar(trapezioRepetido));


        // MENU 3 - REGRA DE SIMPSON 1/3

                cabecalho("MENU 3 - REGRA DE SIMPSON 1/3");

                /*
                 (a) Simpson 1/3 simples:
                 Utiliza 2 subintervalos.
                 h = (b-a)/2.

                 (b) Simpson 1/3 repetida:
                 Utiliza n subintervalos.
                 n precisa ser par.
                 h = (b-a)/n.

                 (c) Aproximacao de PI:
                 Como a integral de 1/(1+x²) entre 0 e 1
                 corresponde a PI/4, multiplicamos o resultado
                 da integral por 4.

                 (d) Comparacao dos erros:
                 Compara o erro do Simpson repetido com o
                 erro do Trapezio repetido, ambos com n=4.
                 */

        // Calcula o tamanho do passo de cada método
                double hSimpsonSimples = (b - a) / 2;
                double hSimpsonRepetida = (b - a) / n;

                System.out.println("(a) SIMPSON 1/3 SIMPLES");
                System.out.println("Quantidade de subintervalos: 2");
                System.out.println("Passo h: " + formatar(hSimpsonSimples));

                double simpson13Simples = integracao.simpson13Simples(f, a, b);

                System.out.println("Resultado: " + formatar(simpson13Simples));


                System.out.println("\n(b) SIMPSON 1/3 REPETIDA");
                System.out.println("Quantidade de subintervalos: " + n);
                System.out.println("Passo h: " + formatar(hSimpsonRepetida));

                double simpson13Repetida = integracao.simpson13Repetida(f, a, b, n);

                System.out.println("Resultado: " + formatar(simpson13Repetida));


        // (c) APROXIMACAO DE PI

                System.out.println("\n(c) APROXIMACAO DE PI");

                double piAproximado = 4 * simpson13Repetida;
                double erroPi = Math.abs(Math.PI - piAproximado);

                System.out.println("PI aproximado: " + formatar(piAproximado));
                System.out.println("PI real:       " + formatar(Math.PI));
                System.out.println("Erro da aproximacao de PI: " + formatar(erroPi));

        // Conta quantas casas decimais coincidem após arredondamento
                int casasCorretas = 0;

                for (int casas = 1; casas <= 10; casas++) {
                    if (String.format("%." + casas + "f", piAproximado)
                            .equals(String.format("%." + casas + "f", Math.PI))) {
                        casasCorretas = casas;
                    } else {
                        break;
                    }
                }

                System.out.println("Casas decimais corretas: " + casasCorretas);


        // (d) COMPARACAO DOS ERROS

                System.out.println("\n(d) COMPARACAO DOS ERROS");

                double erroSimpson = Math.abs(exato - simpson13Repetida);
                double erroTrapezio = Math.abs(exato - trapezioRepetido);

                System.out.println("Erro do Simpson 1/3 repetido: " + formatar(erroSimpson));
                System.out.println("Erro do Trapezio repetido:   " + formatar(erroTrapezio));

                System.out.println("\nExplicacao:");
                System.out.println("Ambos os metodos utilizam 5 avaliacoes da funcao.");
                System.out.println("O Trapezio aproxima a funcao por segmentos de retas.");
                System.out.println("Simpson 1/3 aproxima a funcao por parabola,");
                System.out.println("representando melhor sua curvatura neste problema.");

        // MENU 4 - REGRA DE SIMPSON 3/8

        cabecalho("MENU 4 - REGRA DE SIMPSON 3/8");

        /*
         simpson38Simples(f, a, b)
         Utiliza exatamente 3 subintervalos.
         simpson38Repetida(f, a, b, n)
         Utiliza n subintervalos.
         n precisa ser múltiplo de 3.
         */

        double simpson38Simples = integracao.simpson38Simples(f, a, b);
        double simpson38Repetida = integracao.simpson38Repetida(f, a, b, n);

        System.out.println("Simpson 3/8 simples  : " + formatar(simpson38Simples));
        System.out.println("Simpson 3/8 repetida : " + formatar(simpson38Repetida));

        // ============================================================
        // MENU 5 - COMPARAÇÃO DOS ERROS
        // ============================================================

        cabecalho("MENU 5 - COMPARAÇÃO DOS ERROS");

        /*
         Só utilize esta parte quando conhecer o valor exato da integral.
         erro absoluto = |valor exato - valor aproximado|
         erro com sinal = valor exato - valor aproximado
         */

        System.out.println("Valor exato: " + formatar(exato));

        imprimirErro("Riemann esquerda", riemannEsquerda, exato);
        imprimirErro("Riemann ponto médio", riemannMeio, exato);
        imprimirErro("Riemann direita", riemannDireita, exato);
        imprimirErro("Trapézio simples", trapezioSimples, exato);
        imprimirErro("Trapézio repetido", trapezioRepetido, exato);
        imprimirErro("Simpson 1/3 simples", simpson13Simples, exato);
        imprimirErro("Simpson 1/3 repetida", simpson13Repetida, exato);
       imprimirErro("Simpson 3/8 simples", simpson38Simples, exato);
        imprimirErro("Simpson 3/8 repetida", simpson38Repetida, exato);


        // ============================================================
        // MENU 5.1 - LIMITANTE DO ERRO DO TRAPÉZIO
        // ============================================================

        cabecalho("MENU 5.1 - LIMITANTE DO ERRO DO TRAPÉZIO");

        /*
         * Fórmula do limitante do erro do Trapézio Repetido:
         *
         * |E| <= ((b - a) * h² / 12) * M2
         *
         * M2 = máximo valor de |f''(x)| no intervalo [a,b].
         * h  = tamanho de cada subintervalo: (b-a)/n.
         *
         * PARÂMETROS:
         * a  = limite inferior.
         * b  = limite superior.
         * n  = quantidade de subintervalos.
         * M2 = máximo de |f''(x)| fornecido ou calculado.
         *
         * O erro real deve ser menor ou igual ao limitante.
         */

        double M2 = 2; // max |f''(x)| no intervalo [0,1]

        double hErro = (b - a) / n;

        double limiteErro = ((b - a) * Math.pow(hErro, 2) / 12.0) * M2; // isso é fórmula, não mude

        double erroReal = Math.abs(exato - trapezioRepetido);

        System.out.println("Método: Trapézio Repetido");
        System.out.println("M2 = " + M2);
        System.out.println("h = " + formatar(hErro));

        System.out.printf(
                "Limitante do erro = (b-a)*h²/12 * M2 = %.9f%n",
                limiteErro
        );

        System.out.printf("Erro real = %.9f%n", erroReal);

        System.out.println(
                erroReal <= limiteErro
                        ? "O erro real está dentro do limitante."
                        : "O erro real ultrapassou o limitante."
        );

        // MENU 6 - DADOS TABELADOS
        cabecalho("MENU 6 - INTEGRAÇÃO COM DADOS TABELADOS");

        /*
         Quando a questão fornecer uma tabela, coloque os valores da função no vetor y.
         h = distância constante entre os pontos.
         Exemplo:
         y = {0, 12, 20, 25, 27, 26, 22}
         h = 10
         Neste exemplo existem 7 pontos e 6 subintervalos.
         */

        double h = 0.5;
        double[] y = {
                1.0000, 1.6487, 2.7183, 4.4817,
                7.3891, 12.1825, 20.0855
        };

        double trapezioTabela = integracao.trapezioTabelado(y, h);
        double simpson13Tabela = integracao.simpson13Tabelado(y, h);
        double simpson38Tabela = integracao.simpson38Tabelado(y, h);

        System.out.println("Trapézio tabelado    : " + formatar(trapezioTabela));
        System.out.println("Simpson 1/3 tabelado : " + formatar(simpson13Tabela));
        System.out.println("Simpson 3/8 tabelado : " + formatar(simpson38Tabela));

        // MENU 7 - TRAPÉZIO COM PASSO VARIÁVEL

        cabecalho("MENU 7 - TRAPÉZIO COM PASSO VARIÁVEL");

        /*
         trapezioPassoVariavel(x, y)
         x = pontos do eixo horizontal.
         y = valores da função correspondentes a cada ponto.
         CHAME QUANDO:
         Os pontos não estiverem igualmente espaçados.
         */

        double[] pontosX = {0, 1, 2.5, 4, 6};
        double[] valoresY = {0, 2, 3, 2.5, 1};

        double trapezioVariavel = integracao.trapezioPassoVariavel(pontosX, valoresY);

        System.out.println("Trapézio com passo variável : " + formatar(trapezioVariavel));

        // MENU 8 - SIMPSON COMBINADO
        cabecalho("MENU 8 - SIMPSON COMBINADO");

        /*
         simpsonCombinado(y, h)
         Utiliza Simpson 1/3 ou 3/8, ou combina os dois.
         CHAME QUANDO:
         A quantidade de subintervalos não permitir utilizar
         somente Simpson 1/3 ou somente Simpson 3/8.
         Exemplo:
         6 pontos = 5 subintervalos.
         Como 5 é ímpar e não é múltiplo de 3, é necessário combinar.
         */

        double hCombinado = 0.5;
        double[] dadosCombinados = {
                1.0000, 1.6487, 2.7183,
                4.4817, 7.3891, 12.1825
        };
        double combinado = integracao.simpsonCombinado(dadosCombinados, hCombinado);
        System.out.println("Quantidade de pontos        : " + dadosCombinados.length);
        System.out.println("Quantidade de subintervalos : " + (dadosCombinados.length - 1));
        System.out.println("Simpson combinado            : " + formatar(combinado));

        // ============================================================
        // MENU 9 - IMPRESSÃO DE TODOS OS PESOS
        // ============================================================

                cabecalho("MENU 9 - IMPRESSÃO DE TODOS OS PESOS");

        // ------------------------------------------------------------
        // 1. SOMA DE RIEMANN
        // ------------------------------------------------------------

                System.out.println("\n1. SOMA DE RIEMANN");

                double[] pesosRiemann = new double[n];

                for (int i = 0; i < n; i++) {
                    pesosRiemann[i] = 1;
                }

                imprimirPesos("Riemann", pesosRiemann);


        // ------------------------------------------------------------
        // 2. REGRA DO TRAPÉZIO
        // ------------------------------------------------------------

                System.out.println("\n2. REGRA DO TRAPEZIO");

        // Trapézio simples
                double[] pesosTrapezioSimples = {1, 1};

                imprimirPesos("Trapezio simples", pesosTrapezioSimples);

        // Trapézio repetido
                double[] pesosTrapezioRepetido = new double[n + 1];

                for (int i = 0; i <= n; i++) {
                    if (i == 0 || i == n) {
                        pesosTrapezioRepetido[i] = 1;
                    } else {
                        pesosTrapezioRepetido[i] = 2;
                    }
                }

                imprimirPesos("Trapezio repetido", pesosTrapezioRepetido);


        // ------------------------------------------------------------
        // 3. REGRA DE SIMPSON 1/3
        // ------------------------------------------------------------

                System.out.println("\n3. REGRA DE SIMPSON 1/3");

        // Simpson 1/3 simples
                double[] pesosSimpson13Simples = {1, 4, 1};

                imprimirPesos("Simpson 1/3 simples", pesosSimpson13Simples);

        // Simpson 1/3 repetida
                double[] pesosSimpson13Repetida = new double[n + 1];

                for (int i = 0; i <= n; i++) {
                    if (i == 0 || i == n) {
                        pesosSimpson13Repetida[i] = 1;
                    } else if (i % 2 != 0) {
                        pesosSimpson13Repetida[i] = 4;
                    } else {
                        pesosSimpson13Repetida[i] = 2;
                    }
                }

                imprimirPesos("Simpson 1/3 repetida", pesosSimpson13Repetida);


        // ------------------------------------------------------------
        // 4. REGRA DE SIMPSON 3/8
        // ------------------------------------------------------------

                System.out.println("\n4. REGRA DE SIMPSON 3/8");

        // Simpson 3/8 simples
                double[] pesosSimpson38Simples = {1, 3, 3, 1};

                imprimirPesos("Simpson 3/8 simples", pesosSimpson38Simples);

        // Simpson 3/8 repetida
                double[] pesosSimpson38Repetida = new double[n + 1];

                for (int i = 0; i <= n; i++) {
                    if (i == 0 || i == n) {
                        pesosSimpson38Repetida[i] = 1;
                    } else if (i % 3 == 0) {
                        pesosSimpson38Repetida[i] = 2;
                    } else {
                        pesosSimpson38Repetida[i] = 3;
                    }
                }

                imprimirPesos("Simpson 3/8 repetida", pesosSimpson38Repetida);


        // ------------------------------------------------------------
        // 5. DADOS TABELADOS
        // ------------------------------------------------------------

                System.out.println("\n5. DADOS TABELADOS");

        // Trapézio tabelado
                double[] pesosTrapezioTabela = new double[y.length];

                for (int i = 0; i < y.length; i++) {
                    if (i == 0 || i == y.length - 1) {
                        pesosTrapezioTabela[i] = 1;
                    } else {
                        pesosTrapezioTabela[i] = 2;
                    }
                }

                imprimirPesos("Trapezio tabelado", pesosTrapezioTabela);

        // Simpson 1/3 tabelado
                double[] pesosSimpson13Tabela = new double[y.length];

                for (int i = 0; i < y.length; i++) {
                    if (i == 0 || i == y.length - 1) {
                        pesosSimpson13Tabela[i] = 1;
                    } else if (i % 2 != 0) {
                        pesosSimpson13Tabela[i] = 4;
                    } else {
                        pesosSimpson13Tabela[i] = 2;
                    }
                }

                imprimirPesos("Simpson 1/3 tabelado", pesosSimpson13Tabela);

        // Simpson 3/8 tabelado
                double[] pesosSimpson38Tabela = new double[y.length];

                for (int i = 0; i < y.length; i++) {
                    if (i == 0 || i == y.length - 1) {
                        pesosSimpson38Tabela[i] = 1;
                    } else if (i % 3 == 0) {
                        pesosSimpson38Tabela[i] = 2;
                    } else {
                        pesosSimpson38Tabela[i] = 3;
                    }
                }

                imprimirPesos("Simpson 3/8 tabelado", pesosSimpson38Tabela);


        // ------------------------------------------------------------
        // 6. TRAPÉZIO COM PASSO VARIÁVEL
        // ------------------------------------------------------------

                System.out.println("\n6. TRAPEZIO COM PASSO VARIAVEL");

        // Os pesos são os coeficientes de cada valor de y na soma.
                double[] pesosTrapezioVariavel = new double[valoresY.length];

                for (int i = 0; i < valoresY.length; i++) {

                    if (i == 0) {
                        pesosTrapezioVariavel[i] =
                                (pontosX[1] - pontosX[0]) / 2.0;

                    } else if (i == valoresY.length - 1) {
                        pesosTrapezioVariavel[i] =
                                (pontosX[i] - pontosX[i - 1]) / 2.0;

                    } else {
                        pesosTrapezioVariavel[i] =
                                (pontosX[i + 1] - pontosX[i - 1]) / 2.0;
                    }
                }

                imprimirPesos("Trapezio passo variavel", pesosTrapezioVariavel);


        // ------------------------------------------------------------
        // 7. SIMPSON COMBINADO
        // ------------------------------------------------------------

                System.out.println("\n7. SIMPSON COMBINADO");

        // Para o exemplo atual: 5 subintervalos.
        // São utilizados Simpson 3/8 nos três primeiros
        // e Simpson 1/3 nos dois últimos.
        //
        // Os pesos abaixo já estão combinados,
        // considerando o fator h/24.

                double[] pesosSimpsonCombinado = {9, 27, 27, 17, 32, 8};

                imprimirPesos("Simpson combinado (fator h/24)",
                        pesosSimpsonCombinado);

        // ============================================================
        // FIM
        // ============================================================

        cabecalho("FIM DOS CÁLCULOS");
    }

    // ================================================================
    // MÉTODOS AUXILIARES PARA ORGANIZAR A IMPRESSÃO
    // ================================================================

    /*
     * Imprime o título de cada menu.
     *
     * titulo = texto que aparecerá como título.
     */
    public static void cabecalho(String titulo) {
        System.out.println("\n==============================================");
        System.out.println(titulo);
        System.out.println("==============================================");
    }

    /*
     * Mostra:
     * - valor aproximado;
     * - erro absoluto;
     * - erro com sinal.
     *
     * nome = nome do método.
     * aproximado = resultado calculado.
     * exato = valor exato da integral.
     */
    public static void imprimirErro(String nome, double aproximado, double exato) {
        double erroAbsoluto = Math.abs(exato - aproximado);
        double erroComSinal = exato - aproximado;

        System.out.printf(
                "%-24s | Aproximação: %.9f | Erro: %.3e | Sinal: %+.3e%n",
                nome,
                aproximado,
                erroAbsoluto,
                erroComSinal
        );
    }

    /*
     * Formata os resultados com 9 casas decimais.
     *
     * valor = número que será formatado.
     */
    public static String formatar(double valor) {
        return String.format("%.9f", valor);
    }

    /*
     * Imprime a sequência de pesos de um método.
     *
     * nome = nome do método de integração.
     * pesos = vetor contendo os pesos calculados.
     */
    public static void imprimirPesos(String nome, double[] pesos) {

        System.out.println("\n" + nome + ":");

        System.out.print("Pesos: ");

        for (int i = 0; i < pesos.length; i++) {

            if (pesos[i] == Math.rint(pesos[i])) {
                System.out.print((int) pesos[i]);
            } else {
                System.out.printf("%.4f", pesos[i]);
            }

            if (i < pesos.length - 1) {
                System.out.print(" - ");
            }
        }

        System.out.println();
    }
}
