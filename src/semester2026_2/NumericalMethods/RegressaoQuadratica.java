package semester2026_2.NumericalMethods;

public class RegressaoQuadratica {

    // Verifica se os dados recebidos permitem realizar o ajuste.
    public static void validarDados(double[] x, double[] y) {

        if (x == null || y == null) {
            throw new IllegalArgumentException("Os vetores não podem ser nulos.");
        }

        if (x.length != y.length) {
            throw new IllegalArgumentException("Os vetores devem ter o mesmo tamanho.");
        }

        if (x.length < 3) {
            throw new IllegalArgumentException(
                    "São necessários pelo menos 3 pontos para o ajuste quadrático."
            );
        }

        // Verifica se todos os valores são números válidos.
        for (int i = 0; i < x.length; i++) {
            if (!Double.isFinite(x[i]) || !Double.isFinite(y[i])) {
                throw new IllegalArgumentException("Os dados devem ser números finitos.");
            }
        }

        // Conta quantos valores de x são diferentes.
        // Para determinar a, b e c de maneira única, precisamos
        // de pelo menos 3 valores distintos de x.
        int distintos = 0;

        for (int i = 0; i < x.length; i++) {
            boolean jaExiste = false;

            for (int j = 0; j < i; j++) {
                if (x[i] == x[j]) {
                    jaExiste = true;
                    break;
                }
            }

            if (!jaExiste) {
                distintos++;
            }
        }

        if (distintos < 3) {
            throw new IllegalArgumentException(
                    "O ajuste quadrático exige pelo menos 3 valores distintos de x."
            );
        }
    }

    // Calcula os coeficientes a, b e c da função:
    // f(x) = a + bx + cx²
    public static double[] ajustar(double[] x, double[] y) {

        validarDados(x, y);

        int n = x.length;

        // Somatórios necessários para montar as equações normais.
        double sx = 0;
        double sx2 = 0;
        double sx3 = 0;
        double sx4 = 0;
        double sy = 0;
        double sxy = 0;
        double sx2y = 0;

        for (int i = 0; i < n; i++) {

            double x2 = x[i] * x[i];
            double x3 = x2 * x[i];
            double x4 = x3 * x[i];

            sx += x[i];
            sx2 += x2;
            sx3 += x3;
            sx4 += x4;

            sy += y[i];
            sxy += x[i] * y[i];
            sx2y += x2 * y[i];
        }

        // Sistema de equações normais:
        //
        // [ n    Σx    Σx² ] [ a ]   [ Σy   ]
        // [ Σx   Σx²   Σx³ ] [ b ] = [ Σxy  ]
        // [ Σx²  Σx³   Σx⁴ ] [ c ]   [ Σx²y ]

        double[][] matriz = {
                {n, sx, sx2},
                {sx, sx2, sx3},
                {sx2, sx3, sx4}
        };

        double[] resultados = {sy, sxy, sx2y};

        // Resolve o sistema e retorna {a, b, c}.
        return eliminacaoGauss(matriz, resultados);
    }

    // Resolve um sistema linear usando eliminação de Gauss
    // com pivoteamento parcial.
    public static double[] eliminacaoGauss(double[][] matriz, double[] resultados) {

        int n = resultados.length;

        // Cria uma matriz aumentada para não alterar a original.
        double[][] aumentada = new double[n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                aumentada[i][j] = matriz[i][j];
            }

            aumentada[i][n] = resultados[i];
        }

        // Etapa 1: eliminação para transformar a matriz em triangular superior.
        for (int k = 0; k < n; k++) {

            // Procura o maior pivô em módulo na coluna atual.
            int linhaPivo = k;

            for (int i = k + 1; i < n; i++) {
                if (Math.abs(aumentada[i][k]) >
                        Math.abs(aumentada[linhaPivo][k])) {

                    linhaPivo = i;
                }
            }

            // Troca as linhas quando necessário.
            double[] auxiliar = aumentada[k];
            aumentada[k] = aumentada[linhaPivo];
            aumentada[linhaPivo] = auxiliar;

            if (Math.abs(aumentada[k][k]) < 1e-12) {
                throw new IllegalArgumentException(
                        "Sistema sem solução única: matriz singular ou pivô muito pequeno."
                );
            }

            // Zera os elementos abaixo do pivô.
            for (int i = k + 1; i < n; i++) {

                double fator = aumentada[i][k] / aumentada[k][k];

                for (int j = k; j <= n; j++) {
                    aumentada[i][j] -= fator * aumentada[k][j];
                }
            }
        }

        // Etapa 2: substituição retroativa.
        double[] solucao = new double[n];

        for (int i = n - 1; i >= 0; i--) {

            double soma = aumentada[i][n];

            for (int j = i + 1; j < n; j++) {
                soma -= aumentada[i][j] * solucao[j];
            }

            solucao[i] = soma / aumentada[i][i];
        }

        return solucao;
    }

    // Calcula o valor previsto pela função quadrática.
    public static double prever(double[] coeficientes, double x) {

        double a = coeficientes[0];
        double b = coeficientes[1];
        double c = coeficientes[2];

        return a + b * x + c * x * x;
    }

    // Calcula os resíduos: eᵢ = yᵢ - ŷᵢ.
    public static double[] calcularResiduos(
            double[] x, double[] y, double[] coeficientes
    ) {

        double[] residuos = new double[x.length];

        for (int i = 0; i < x.length; i++) {
            double previsto = prever(coeficientes, x[i]);
            residuos[i] = y[i] - previsto;
        }

        return residuos;
    }

    // Calcula a soma dos quadrados dos resíduos:
    // Smin = Σ(yi - ŷi)².
    public static double calcularSMin(double[] residuos) {

        double soma = 0;

        for (double residuo : residuos) {
            soma += residuo * residuo;
        }

        return soma;
    }

    // Calcula o coeficiente de determinação R².
    // R² = 1 - (Sr / St).
    public static double calcularR2(double[] y, double[] residuos) {

        double media = 0;

        for (double valor : y) {
            media += valor;
        }

        media /= y.length;

        double st = 0;

        for (double valor : y) {
            st += Math.pow(valor - media, 2);
        }

        double sr = calcularSMin(residuos);

        // Quando todos os valores de y são iguais,
        // o denominador é zero e R² não pode ser calculado
        // pela fórmula usual.
        if (st == 0) {
            return Double.NaN;
        }

        return 1 - (sr / st);
    }

    // Calcula o determinante da matriz das equações normais.
    // Se for diferente de zero, a matriz é invertível.
    public static double calcularDeterminante(double[][] m) {

        return
                m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                        - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                        + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    // Monta a matriz normal e calcula seu determinante.
    public static double calcularDeterminanteNormal(double[] x) {

        int n = x.length;

        double sx = 0;
        double sx2 = 0;
        double sx3 = 0;
        double sx4 = 0;

        for (double valor : x) {

            double x2 = valor * valor;

            sx += valor;
            sx2 += x2;
            sx3 += x2 * valor;
            sx4 += x2 * x2;
        }

        double[][] matriz = {
                {n, sx, sx2},
                {sx, sx2, sx3},
                {sx2, sx3, sx4}
        };

        return calcularDeterminante(matriz);
    }

    // Calcula Σeᵢ, Σxᵢeᵢ e Σxᵢ²eᵢ.
    // Para um ajuste quadrático por mínimos quadrados,
    // esses três valores devem ser aproximadamente zero.
    public static double[] verificarResiduos(double[] x, double[] residuos) {

        double somaE = 0;
        double somaXE = 0;
        double somaX2E = 0;

        for (int i = 0; i < x.length; i++) {

            somaE += residuos[i];
            somaXE += x[i] * residuos[i];
            somaX2E += x[i] * x[i] * residuos[i];
        }

        return new double[] {somaE, somaXE, somaX2E};
    }

    // Calcula os coeficientes da regressão linear:
    // f(x) = a + bx.
    // Ela será usada para comparar seu R² com o quadrático.
    public static double[] ajustarLinear(double[] x, double[] y) {

        if (x == null || y == null || x.length != y.length || x.length < 2) {
            throw new IllegalArgumentException("Dados inválidos para regressão linear.");
        }

        double sx = 0;
        double sy = 0;
        double sx2 = 0;
        double sxy = 0;

        int n = x.length;

        for (int i = 0; i < n; i++) {
            sx += x[i];
            sy += y[i];
            sx2 += x[i] * x[i];
            sxy += x[i] * y[i];
        }

        // Equações normais da regressão linear:
        //
        // [ n   Σx  ] [a] = [Σy ]
        // [ Σx  Σx² ] [b]   [Σxy]

        double[][] matriz = {
                {n, sx},
                {sx, sx2}
        };

        double[] resultados = {sy, sxy};

        return eliminacaoGauss(matriz, resultados);
    }

    // Calcula as previsões e os resíduos da regressão linear.
    public static double[] calcularResiduosLinear(
            double[] x, double[] y, double[] coeficientes
    ) {

        double[] residuos = new double[x.length];

        for (int i = 0; i < x.length; i++) {

            double previsto = coeficientes[0] + coeficientes[1] * x[i];

            residuos[i] = y[i] - previsto;
        }

        return residuos;
    }
}
