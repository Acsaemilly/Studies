
package semester2026_2.NumericalMethods;

import java.util.Locale;

public class TesteRegressaoQuadratica {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        /*
        1) x -> Vetor com os valores da variável independente.
           Exemplo: x = {1, 2, 3, 4};
        2) y -> Vetor com os valores observados da variável dependente.
           Exemplo: y = {2, 3, 6, 11};
        3) novoX -> Valor de x onde deseja calcular uma previsão.
           Exemplo: se pedir para estimar f(5), coloque novoX = 5.0;
        4) compararLinear -> Define se deseja comparar a regressão quadrática
           com a regressão linear.
           true  = realiza a comparação.
           false = não realiza a comparação.

        Modelo ajustado:
        f(x) = a + bx + cx²
        */

        //DADOS DA QUESTÃO
        double[] x = { -2, -1, 0, 1, 2 };
        double[] y = { 7.9, 3.1, 1.0, 1.9, 6.2 };
        double novoX = 3.0;
        boolean compararLinear = true;

        // MENU 1 - TABELA DOS SOMATÓRIOS

        cabecalho("MENU 1 - TABELA DOS SOMATORIOS");

        /*
        Exibe:
        x, y, x², x³, x⁴, xy e x²y.

        Também calcula os somatórios utilizados
        para montar as equações normais.
        */

        imprimirTabelaSomatorios(x, y);

        // MENU 2 - FUNÇÃO QUADRÁTICA AJUSTADA

        cabecalho("MENU 2 - FUNCAO QUADRATICA");

        /*
        ajustar(x, y):
        Resolve o sistema linear 3x3 das equações normais
        e retorna os coeficientes [a, b, c].
        */

        double[] coeficientes = RegressaoQuadratica.ajustar(x, y);

        double a = coeficientes[0];
        double b = coeficientes[1];
        double c = coeficientes[2];

        System.out.printf("a = %.8f%n", a);
        System.out.printf("b = %.8f%n", b);
        System.out.printf("c = %.8f%n", c);

        System.out.printf(
                "f(x) = %.8f %+.8fx %+.8fx²%n",
                a, b, c
        );

        // MENU 3 - TABELA DO AJUSTE E RESÍDUOS

        cabecalho("MENU 3 - TABELA DO AJUSTE E RESIDUOS");

        /*
        calcularResiduos(x, y, coeficientes):
        Calcula e_i = y_i - f(x_i) para cada ponto.
        */

        double[] residuos = RegressaoQuadratica.calcularResiduos(
                x, y, coeficientes
        );

        imprimirTabelaAjuste(x, y, coeficientes, residuos);

        // MENU 4 - QUALIDADE DO AJUSTE

        cabecalho("MENU 4 - QUALIDADE DO AJUSTE");

        /*
        Smin = soma dos quadrados dos resíduos.
        R² = coeficiente de determinação.

        Quanto menor Smin, melhor o ajuste.
        Quanto mais próximo de 1 for R², melhor o ajuste.
        */

        double sMin = RegressaoQuadratica.calcularSMin(residuos);

        double r2 = RegressaoQuadratica.calcularR2(y, residuos);

        System.out.printf(
                "Soma dos quadrados dos residuos = %.10f%n",
                sMin
        );

        System.out.printf("R² = %.10f%n", r2);

        // MENU 5 - VERIFICAÇÃO DOS RESÍDUOS

        cabecalho("MENU 5 - VERIFICACAO DOS RESIDUOS");

        /*
        Pela propriedade de ortogonalidade dos mínimos quadrados:

        Σe    ≈ 0
        Σxe   ≈ 0
        Σx²e  ≈ 0
        */

        double[] verificacoes = RegressaoQuadratica.verificarResiduos(
                x, residuos
        );

        System.out.printf(
                "Soma dos residuos (Σe)    = %.10f%n",
                verificacoes[0]
        );

        System.out.printf(
                "Soma de x * e (Σxe)       = %.10f%n",
                verificacoes[1]
        );

        System.out.printf(
                "Soma de x² * e (Σx²e)     = %.10f%n",
                verificacoes[2]
        );

        System.out.println("Os valores devem ser aproximadamente zero.");

        // MENU 6 - MATRIZ NORMAL E DETERMINANTE

        cabecalho("MENU 6 - MATRIZ NORMAL E DETERMINANTE");

        /*
        calcularDeterminanteNormal(x):
        Calcula o determinante da matriz normal.

        D != 0 -> existe solução única.
        D = 0  -> matriz singular, sem solução única.
        */

        double determinante = RegressaoQuadratica.calcularDeterminanteNormal(x);

        System.out.printf("Determinante = %.10f%n", determinante);

        if (Math.abs(determinante) < 1e-10) {

            System.out.println(
                    "A matriz e singular: nao existe solucao unica."
            );

        } else {

            System.out.println(
                    "A matriz e invertivel: existe solucao unica."
            );
        }

        // MENU 7 - PREVISÃO PARA NOVO VALOR DE X

        cabecalho("MENU 7 - PREVISAO PARA NOVO VALOR DE X");

        /*
        prever(coeficientes, novoX):
        Calcula f(novoX) = a + b*novoX + c*novoX².
        */

        double previsao = RegressaoQuadratica.prever(
                coeficientes, novoX
        );

        System.out.printf(
                "Para x = %.2f, f(x) = %.8f%n",
                novoX, previsao
        );

        // MENU 8 - COMPARAÇÃO COM REGRESSÃO LINEAR

        cabecalho("MENU 8 - COMPARACAO COM REGRESSAO LINEAR");

        /*
        Compara os resultados da regressão quadrática
        com os resultados da regressão linear.

        A comparação é realizada somente se compararLinear = true.
        */

        if (compararLinear) {

            double[] coeficientesLineares =
                    RegressaoQuadratica.ajustarLinear(x, y);

            double[] residuosLineares =
                    RegressaoQuadratica.calcularResiduosLinear(
                            x, y, coeficientesLineares
                    );

            double r2Linear =
                    RegressaoQuadratica.calcularR2(y, residuosLineares);

            System.out.printf(
                    "Funcao linear: f(x) = %.8f %+.8fx%n",
                    coeficientesLineares[0],
                    coeficientesLineares[1]
            );

            System.out.printf("R² linear     = %.10f%n", r2Linear);

            System.out.printf("R² quadratico = %.10f%n", r2);

            System.out.println(
                    "O ajuste quadratico possui Smin menor ou igual ao linear."
            );

        } else {

            System.out.println(
                    "Comparacao linear desativada (compararLinear = false)."
            );
        }

        // ============================================================
        // FIM
        // ============================================================

        cabecalho("FIM DOS CALCULOS");
    }

    // ================================================================
    // MÉTODOS AUXILIARES PARA ORGANIZAR A IMPRESSÃO
    // ================================================================

    /*
    Imprime o título de cada seção.
    */

    public static void cabecalho(String titulo) {

        System.out.println("\n==============================================");
        System.out.println(titulo);
        System.out.println("==============================================");
    }

    /*
    Formata os valores com 8 casas decimais.
    */

    public static String formatar(double valor) {

        return String.format("%.8f", valor);
    }

    /*
    Exibe a tabela dos somatórios necessários
    para montar as equações normais.
    */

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
                "%8s %8s %8s %8s %8s %8s %8s%n",
                "x", "y", "x²", "x³", "x⁴", "xy", "x²y"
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

            sx += x[i];
            sy += y[i];

            sx2 += x2;
            sx3 += x3;
            sx4 += x4;

            sxy += xy;
            sx2y += x2y;
        }

        System.out.println(
                "--------------------------------------------------------------"
        );

        System.out.printf(
                "SOMAS: Σx=%.2f | Σy=%.2f | Σx²=%.2f | Σx³=%.2f%n",
                sx, sy, sx2, sx3
        );

        System.out.printf(
                "       Σx⁴=%.2f | Σxy=%.2f | Σx²y=%.2f%n",
                sx4, sxy, sx2y
        );
    }

    /*
    Exibe os valores observados, previstos e os resíduos.
    */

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

            double previsto = RegressaoQuadratica.prever(
                    coeficientes, x[i]
            );

            System.out.printf(
                    "%10.2f %12.4f %12.4f %12.6f%n",
                    x[i], y[i], previsto, residuos[i]
            );
        }
    }
}
