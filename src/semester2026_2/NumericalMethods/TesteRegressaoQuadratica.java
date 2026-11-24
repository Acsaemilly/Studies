package semester2026_2.NumericalMethods;
import java.util.Locale;
public class TesteRegressaoQuadratica {

    public static void main(String[] args) {

        // Define o ponto como separador decimal na saída.
        Locale.setDefault(Locale.US);

        // QUESTÃO 2 - Dados simétricos.
        double[] x2 = {-2, -1, 0, 1, 2};
        double[] y2 = {7.9, 3.1, 1.0, 1.9, 6.2};

        executarTeste(
                "QUESTÃO 2 - DADOS SIMÉTRICOS",
                x2,
                y2,
                3,
                true
        );

        // QUESTÃO 3 - Distância de frenagem.
        double[] x3 = {20, 40, 60, 80, 100};
        double[] y3 = {5.8, 15.2, 30.5, 51.1, 77.6};

        executarTeste(
                "QUESTÃO 3 - DISTÂNCIA DE FRENAGEM",
                x3,
                y3,
                90,
                false
        );

        // QUESTÃO 4 - Dados com ajuste quadrático exato.
        double[] x4 = {1, 2, 3, 4};
        double[] y4 = {2, 3, 6, 11};

        executarTeste(
                "QUESTÃO 4 - AJUSTE EXATO",
                x4,
                y4,
                5,
                false
        );
    }

    // Executa os cálculos e apresenta os resultados de um conjunto de dados.
    public static void executarTeste(
            String titulo,
            double[] x,
            double[] y,
            double novoX,
            boolean compararLinear
    ) {

        System.out.println("\n==========================================");
        System.out.println(titulo);
        System.out.println("==========================================");

        // 1. Exibe os dados e os somatórios usados nas equações normais.
        imprimirTabelaSomatorios(x, y);

        // 2. Calcula os coeficientes da função quadrática.
        double[] coeficientes = RegressaoQuadratica.ajustar(x, y);

        double a = coeficientes[0];
        double b = coeficientes[1];
        double c = coeficientes[2];

        System.out.println("\n--- FUNÇÃO QUADRÁTICA ---");

        System.out.printf("a = %.8f%n", a);
        System.out.printf("b = %.8f%n", b);
        System.out.printf("c = %.8f%n", c);

        System.out.printf(
                "f(x) = %.8f %+.8fx %+.8fx²%n",
                a, b, c
        );

        // 3. Calcula os resíduos e apresenta a tabela de ajuste.
        double[] residuos =
                RegressaoQuadratica.calcularResiduos(x, y, coeficientes);

        imprimirTabelaAjuste(x, y, coeficientes, residuos);

        // 4. Calcula a soma dos quadrados dos resíduos e o R².
        double sMin = RegressaoQuadratica.calcularSMin(residuos);
        double r2 = RegressaoQuadratica.calcularR2(y, residuos);

        System.out.println("\n--- QUALIDADE DO AJUSTE ---");

        System.out.printf("Soma dos quadrados dos residuos = %.10f%n", sMin);
        System.out.printf("R² = %.10f%n", r2);

        // 5. Verifica as propriedades dos resíduos.
        double[] verificacoes =
                RegressaoQuadratica.verificarResiduos(x, residuos);

        System.out.println("\n--- VERIFICACAO DOS RESIDUOS ---");

        System.out.printf("Soma dos residuos (Σe)       = %.10f%n", verificacoes[0]);
        System.out.printf("Soma de x * e (Σxe)          = %.10f%n", verificacoes[1]);
        System.out.printf("Soma de x² * e (Σx²e)        = %.10f%n", verificacoes[2]);

        System.out.println(
                "Os valores devem ser aproximadamente zero."
        );

        // 6. Calcula o determinante da matriz normal.
        double determinante =
                RegressaoQuadratica.calcularDeterminanteNormal(x);

        System.out.println("\n--- MATRIZ NORMAL ---");

        System.out.printf("Determinante = %.10f%n", determinante);

        if (Math.abs(determinante) < 1e-10) {
            System.out.println("A matriz e singular: nao existe solucao unica.");
        } else {
            System.out.println("A matriz e invertivel: existe solucao unica.");
        }

        // 7. Faz uma previsão para um novo valor de x.
        double previsao =
                RegressaoQuadratica.prever(coeficientes, novoX);

        System.out.println("\n--- PREVISAO ---");

        System.out.printf("Para x = %.2f, f(x) = %.8f%n", novoX, previsao);

        // 8. Compara o ajuste quadrático com o linear, quando solicitado.
        if (compararLinear) {

            double[] coeficientesLineares =
                    RegressaoQuadratica.ajustarLinear(x, y);

            double[] residuosLineares =
                    RegressaoQuadratica.calcularResiduosLinear(
                            x, y, coeficientesLineares
                    );

            double r2Linear =
                    RegressaoQuadratica.calcularR2(y, residuosLineares);

            System.out.println("\n--- COMPARACAO COM REGRESSAO LINEAR ---");

            System.out.printf(
                    "Funcao linear: f(x) = %.8f %+.8fx%n",
                    coeficientesLineares[0],
                    coeficientesLineares[1]
            );

            System.out.printf("R² linear    = %.10f%n", r2Linear);
            System.out.printf("R² quadratico = %.10f%n", r2);

            System.out.println(
                    "O ajuste quadratico possui Smin menor ou igual ao linear."
            );
        }
    }

    // Exibe as colunas necessárias para calcular as equações normais.
    public static void imprimirTabelaSomatorios(double[] x, double[] y) {

        double sx = 0;
        double sx2 = 0;
        double sx3 = 0;
        double sx4 = 0;
        double sy = 0;
        double sxy = 0;
        double sx2y = 0;

        System.out.println("\n--- TABELA DOS SOMATORIOS ---");

        System.out.printf(
                "%8s %8s %8s %8s %8s %8s %8s %8s%n",
                "x", "y", "x²", "x³", "x⁴", "xy", "x²y", ""
        );

        for (int i = 0; i < x.length; i++) {

            double x2 = x[i] * x[i];
            double x3 = x2 * x[i];
            double x4 = x3 * x[i];
            double xy = x[i] * y[i];
            double x2y = x2 * y[i];

            System.out.printf(
                    "%8.2f %8.2f %8.2f %8.2f %8.2f %8.2f %8.2f%n",
                    x[i], y[i], x2, x3, x4, xy, x2y
            );

            // Acumula os valores para apresentar os somatórios.
            sx += x[i];
            sy += y[i];
            sx2 += x2;
            sx3 += x3;
            sx4 += x4;
            sxy += xy;
            sx2y += x2y;
        }

        System.out.println("--------------------------------------------------------------");

        System.out.printf(
                "SOMAS: Σx=%.2f | Σy=%.2f | Σx²=%.2f | Σx³=%.2f%n",
                sx, sy, sx2, sx3
        );

        System.out.printf(
                "       Σx⁴=%.2f | Σxy=%.2f | Σx²y=%.2f%n",
                sx4, sxy, sx2y
        );
    }

    // Exibe os valores observados, previstos e os resíduos.
    public static void imprimirTabelaAjuste(
            double[] x,
            double[] y,
            double[] coeficientes,
            double[] residuos
    ) {

        System.out.println("\n--- TABELA DO AJUSTE ---");

        System.out.printf(
                "%10s %12s %12s %12s%n",
                "x", "y", "y previsto", "residuo"
        );

        for (int i = 0; i < x.length; i++) {

            double previsto =
                    RegressaoQuadratica.prever(coeficientes, x[i]);

            System.out.printf(
                    "%10.2f %12.4f %12.4f %12.6f%n",
                    x[i], y[i], previsto, residuos[i]
            );
        }
    }
}