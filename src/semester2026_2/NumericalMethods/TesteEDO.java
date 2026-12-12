package semester2026_2.NumericalMethods;

import java.util.Locale;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;
import semester2026_2.NumericalMethods.MetodosEDO.SistemaEDO;

public class TesteEDO {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        /*

         1. A equação da derivada:   y' = alguma coisa       -> vai na variável 'f'
         2. A condição inicial:      y(t0) = valor           -> t0 vai em 'a', valor vai em 'y0'
         3. Onde você quer chegar:   "Estime y(tf)"          -> tf vai em 'b'
         4. O tamanho do passo:      "com h = ..."           -> usado para calcular 'n'
         --------------------------------------------------------------------------------

         1) f -> SEMPRE que mudar a equação da EDO na questão.
            - O enunciado diz: "y' = y - t"
            - Você escreve:    (t, y) -> y - t
            - ATENÇÃO: Se o enunciado usar 'x' no lugar de 't' (ex: y' = y - x),
              você troca o 'x' por 't' aqui no Java: (t, y) -> y - t.

         2) a -> SUBSTITUA pelo número que está DENTRO do parêntese da condição inicial.
            - Exemplo: Se o enunciado diz y(0) = 2  --> então a = 0.0
            - Exemplo: Se o enunciado diz y(1) = 5  --> então a = 1.0

         3) y0 -> SUBSTITUA pelo número que está DEPOIS do sinal de igual da condição inicial.
            - Exemplo: Se o enunciado diz y(0) = 2  --> então y0 = 2.0
            - Exemplo: Se o enunciado diz y(1) = 5  --> então y0 = 5.0

         4) b -> SUBSTITUA pelo MAIOR valor de t que a questão pede para calcular.
            - Exemplo: "Estime y(0.2) e y(0.4)" -> o objetivo final é 0.4, então b = 0.4.

         5) n -> QUANTIDADE DE PASSOS (quantas vezes o método vai repetir a conta).
            - Se a questão der 'n' direto (ex: "use n = 10 subintervalos"), coloque n = 10.
            - Se a questão der 'h' (ex: "com h = 0.2"), calcule:
              n = (int) Math.round((b - a) / h);
              Exemplo: (0.4 - 0.0) / 0.2 = 2 passos.

         6) solucaoExata -> SUBSTITUA APENAS SE a questão der a fórmula de y(t) para comparar erro.
            - No enunciado: "cuja solução exata é y(t) = t + 1 + e^t"
            - No Java: t -> t + 1.0 + Math.exp(t)
            - E SE A QUESTÃO NÃO DER A SOLUÇÃO EXATA?
              Coloque: DoubleUnaryOperator solucaoExata = t -> Double.NaN;
              (Assim o programa roda normalmente e ignora o cálculo de erro).
         ================================================================================
         */
        DoubleBinaryOperator f = (t, y) -> y*t; // Equação y' = f(t, y)
        DoubleUnaryOperator solucaoExata = t -> Math.exp((t*t) / 2);  // Fórmula de y(t) exata (ou t -> Double.NaN se não tiver)

        double a = 0.0;// Tempo inicial (vem do y(*0*))
        double b = 1.0;// Tempo final   (vem do "Estime y(*0.4*)")
        double y0 = 1.0;// Valor inicial (vem do y(0) = *2*)
        double hDesejado = 0.5;// Passo h dado no enunciado (se a questão der 'n' direto, apague esta linha e defina 'n' abaixo)

        int n = (int) Math.round((b - a) / hDesejado); // Calcula n automaticamente a partir de h!
        double h = (b - a) / n;
        double exatoFinal = solucaoExata.applyAsDouble(b);

        // MENU 1 - MÉTODO DE EULER (EXPLÍCITO)
        cabecalho("MENU 1 - MÉTODO DE EULER (EXPLÍCITO)");

        /*
         euler(f, a, b, y0, n)
         Método de 1ª ordem: y_{k+1} = y_k + h * f(t_k, y_k)
         Utiliza apenas a inclinação no início do intervalo.
         */

        double[] resEuler = MetodosEDO.euler(f, a, b, y0, n);

        System.out.println("Passo h                    : " + formatar(h));
        System.out.println("Valor inicial y(" + a + ")       : " + formatar(resEuler[0]));
        System.out.println("Aproximação final y(" + b + ")   : " + formatar(resEuler[n]));

        // MENU 2 - MÉTODOS DE RUNGE-KUTTA DE 2ª ORDEM (RK2)
        cabecalho("MENU 2 - MÉTODOS DE RUNGE-KUTTA DE 2ª ORDEM (RK2)");

        // (a) RK2 - MÉTODO DE HEUN COM PASSO A PASSO (k1 e k2)
        System.out.println("(a) RK2 - MÉTODO DE HEUN (Passo a passo com k1 e k2)");
        double[] resHeun = MetodosEDO.rk2Heun(f, a, b, y0, n);

        for (int k = 0; k < n; k++) {
            double tk = a + k * h;
            double tProx = a + (k + 1) * h;
            double k1 = f.applyAsDouble(tk, resHeun[k]);
            double k2 = f.applyAsDouble(tProx, resHeun[k] + h * k1);

            System.out.printf("Passo %d (t = %.2f -> t = %.2f): k1 = %.6f | k2 = %.6f | y(%.2f) = %.6f%n",
                    k + 1, tk, tProx, k1, k2, tProx, resHeun[k + 1]);
        }

        // (b) RK2 - MÉTODO DO PONTO MÉDIO COM PASSO A PASSO
        System.out.println("\n(b) RK2 - MÉTODO DO PONTO MÉDIO (Passo a passo)");
        double[] resPontoMedio = MetodosEDO.rk2PontoMedio(f, a, b, y0, n);

        for (int k = 0; k < n; k++) {
            double tk = a + k * h;
            double tProx = a + (k + 1) * h;
            double k1 = f.applyAsDouble(tk, resPontoMedio[k]);
            double k2 = f.applyAsDouble(tk + h / 2.0, resPontoMedio[k] + (h / 2.0) * k1);

            System.out.printf("Passo %d (t = %.2f -> t = %.2f): k1 = %.6f | k2 = %.6f | y(%.2f) = %.6f%n",
                    k + 1, tk, tProx, k1, k2, tProx, resPontoMedio[k + 1]);
        }

        // (c) RK2 - MÉTODO DE RALSTON
        System.out.println("\n(c) RK2 - MÉTODO DE RALSTON");
        double[] resRalston = MetodosEDO.rk2Ralston(f, a, b, y0, n);
        System.out.println("Resultado final y(" + b + "): " + formatar(resRalston[n]));

        // MENU 3 - MÉTODO DE RUNGE-KUTTA DE 4ª ORDEM (RK4)
        cabecalho("MENU 3 - MÉTODO DE RUNGE-KUTTA DE 4ª ORDEM (RK4)");

        double[] resRK4 = MetodosEDO.rk4(f, a, b, y0, n);

        System.out.println("Quantidade de passos (n)   : " + n);
        System.out.println("Passo h                    : " + formatar(h));

        for (int k = 0; k < n; k++) {
            double tk = a + k * h;
            double tProx = a + (k + 1) * h;

            double k1 = f.applyAsDouble(tk, resRK4[k]);
            double k2 = f.applyAsDouble(tk + h / 2.0, resRK4[k] + (h / 2.0) * k1);
            double k3 = f.applyAsDouble(tk + h / 2.0, resRK4[k] + (h / 2.0) * k2);
            double k4 = f.applyAsDouble(tk + h, resRK4[k] + h * k3);

            System.out.printf("Passo %d (t = %.2f -> t = %.2f):%n", k + 1, tk, tProx);
            System.out.printf("  k1 = %.6f | k2 = %.6f | k3 = %.6f | k4 = %.6f%n", k1, k2, k3, k4);
            System.out.printf("  Resultado y(%.2f) = %.9f%n", tProx, resRK4[k + 1]);
        }

        // ============================================================
        // MENU 4 - COMPARAÇÃO DOS ERROS NO PONTO FINAL
        // ============================================================

        cabecalho("MENU 4 - COMPARAÇÃO DOS ERROS NO PONTO FINAL");

        /*
         Só utilize esta parte quando conhecer o valor exato da EDO.
         erro absoluto = |valor exato - valor aproximado|
         erro com sinal = valor exato - valor aproximado
         */

        if (!Double.isNaN(exatoFinal)) {
            System.out.println("Valor exato em t = " + b + ": " + formatar(exatoFinal));

            imprimirErro("Euler (1ª ordem)", resEuler[n], exatoFinal);
            imprimirErro("RK2 - Heun", resHeun[n], exatoFinal);
            imprimirErro("RK2 - Ponto Médio", resPontoMedio[n], exatoFinal);
            imprimirErro("RK2 - Ralston", resRalston[n], exatoFinal);
            imprimirErro("RK4 (4ª ordem)", resRK4[n], exatoFinal);
        } else {
            System.out.println("Solução exata não informada (solucaoExata = NaN).");
        }

        // ============================================================
        // MENU 4.1 - EVOLUÇÃO PASSO A PASSO (TABELA DE TRAJETÓRIA)
        // ============================================================

        cabecalho("MENU 4.1 - EVOLUÇÃO PASSO A PASSO");

        /*
         Exibe a evolução de t_k e as aproximações de cada método
         ao longo de todo o intervalo [a, b].
         Útil quando a questão pede valores intermediários (ex: y(0.2) e y(0.4)).
         */

        System.out.printf("%-6s | %-8s | %-13s | %-13s | %-13s | %-13s | %-13s%n",
                "Passo", "t", "Exato", "Euler", "RK2 (Heun)", "RK2 (Médio)", "RK4");
        System.out.println("-----------------------------------------------------------------------------------------------");

        for (int k = 0; k <= n; k++) {
            double tk = a + k * h;
            double yExatoK = solucaoExata.applyAsDouble(tk);
            System.out.printf("%-6d | %-8.4f | %-13.9f | %-13.9f | %-13.9f | %-13.9f | %-13.9f%n",
                    k, tk, yExatoK, resEuler[k], resHeun[k], resPontoMedio[k], resRK4[k]);
        }

        // ============================================================
        // MENU 4.2 - ANÁLISE DE CONVERGÊNCIA (REDUÇÃO DO PASSO h)
        // ============================================================

        cabecalho("MENU 4.2 - ANÁLISE DE CONVERGÊNCIA (PASSO h vs h/2)");

        /*
         Verifica a ordem de convergência experimental dobrando n (dividindo h por 2):
         - Euler O(h¹): erro cai aproximadamente pela metade (~2x)
         - RK2   O(h²): erro cai aproximadamente 4x
         - RK4   O(h⁴): erro cai aproximadamente 16x
         */

        if (!Double.isNaN(exatoFinal)) {
            int nDobrado = n * 2;
            double erroEulerN = Math.abs(exatoFinal - resEuler[n]);
            double erroEuler2N = Math.abs(exatoFinal - MetodosEDO.euler(f, a, b, y0, nDobrado)[nDobrado]);

            double erroHeunN = Math.abs(exatoFinal - resHeun[n]);
            double erroHeun2N = Math.abs(exatoFinal - MetodosEDO.rk2Heun(f, a, b, y0, nDobrado)[nDobrado]);

            double erroRK4N = Math.abs(exatoFinal - resRK4[n]);
            double erroRK42N = Math.abs(exatoFinal - MetodosEDO.rk4(f, a, b, y0, nDobrado)[nDobrado]);

            System.out.printf("Euler -> Erro(n=%d, h=%.4f): %.3e | Erro(n=%d, h=%.4f): %.3e | Fator redução: %.2fx%n",
                    n, h, erroEulerN, nDobrado, h / 2.0, erroEuler2N, erroEulerN / erroEuler2N);
            System.out.printf("RK2   -> Erro(n=%d, h=%.4f): %.3e | Erro(n=%d, h=%.4f): %.3e | Fator redução: %.2fx%n",
                    n, h, erroHeunN, nDobrado, h / 2.0, erroHeun2N, erroHeunN / erroHeun2N);
            System.out.printf("RK4   -> Erro(n=%d, h=%.4f): %.3e | Erro(n=%d, h=%.4f): %.3e | Fator redução: %.2fx%n",
                    n, h, erroRK4N, nDobrado, h / 2.0, erroRK42N, erroRK4N / erroRK42N);
        } else {
            System.out.println("Solução exata não informada para análise de convergência.");
        }

        // ============================================================
        // MENU 4.3 - VERIFICAÇÃO DE ORDEM COM DADOS TABELADOS
        // ============================================================

        cabecalho("MENU 4.3 - VERIFICAÇÃO DE ORDEM COM DADOS TABELADOS");

        /*
         Quando a questão fornecer uma tabela com passos h (divididos pela metade)
         e seus respectivos erros globais E(h), preencha os vetores abaixo:
         - passosTabela = valores de h (ex: {0.1, 0.05, 0.025})
         - errosTabela  = valores de E(h) correspondentes
         - ordemAssumida = ordem p inteira identificada (1 para Euler, 2 para RK2, 4 para RK4)
           usada para prever o erro do próximo passo (h_ultimo / 2).
         */

        double[] passosTabela = {0.1, 0.05, 0.025};
        double[] errosTabela  = {3.2e-3, 8.1e-4, 2.0e-4};
        int ordemAssumida= 2;

        for (int i = 0; i < errosTabela.length - 1; i++) {
            double razao = errosTabela[i] / errosTabela[i + 1];
            double ordemP = Math.log(razao) / Math.log(2.0); // log2(E(h) / E(h/2))

            System.out.printf("h = %.4f -> h = %.4f | Razão: %.2fx | Ordem p: %.4f%n",
                    passosTabela[i], passosTabela[i + 1], razao, ordemP);
        }

        double proximoH = passosTabela[passosTabela.length - 1] / 2.0;
        double erroPrevisto = errosTabela[errosTabela.length - 1] / Math.pow(2, ordemAssumida);

        System.out.printf("Próximo passo (h = %.4f) | Erro esperado (p=%d): %.2e%n",
                proximoH, ordemAssumida, erroPrevisto);

        // MENU 5 - SISTEMAS DE EDOs (EDO DE 2ª ORDEM / OSCILADOR HARMÔNICO)
        cabecalho("MENU 5 - SISTEMAS DE EDOs (OSCILADOR HARMÔNICO)");

        /*
         Sistema equivalente a x'' + 4x = 0:
         y[0] = x   -> y'[0] = y[1]
         y[1] = x'  -> y'[1] = -4 * y[0]
         */

        double tIniSis = 0.0;
        double tFimSis = 0.2;
        int passosSis  = 2; // Para h = 0.1 -> n = (0.2 - 0.0) / 0.1 = 2 passos
        double hSis    = (tFimSis - tIniSis) / passosSis;

        double[] estadoInicialSis = {1.0, 0.0}; // y[0] = x(0) = 1, y[1] = x'(0) = 0
        SistemaEDO oscilador = (t, y) -> new double[]{ y[1], -4.0 * y[0] };

        double[][] sisEuler = MetodosEDO.eulerSistema(oscilador, tIniSis, tFimSis, estadoInicialSis, passosSis);
        double[][] sisRK4   = MetodosEDO.rk4Sistema(oscilador, tIniSis, tFimSis, estadoInicialSis, passosSis);

        // (b) Dois passos de Euler com h = 0.1 -> estima x(0.2) e x'(0.2)
        System.out.println("(b) EULER PARA SISTEMAS (h = 0.1, 2 passos):");
        System.out.printf("Passo 1 (t=0.1) -> x(0.1) = %.6f | x'(0.1) = %.6f%n", sisEuler[1][0], sisEuler[1][1]);
        System.out.printf("Passo 2 (t=0.2) -> x(0.2) = %.6f | x'(0.2) = %.6f%n", sisEuler[2][0], sisEuler[2][1]);

        // (c) Um passo de RK4 com h = 0.1 -> mostra vetores k1..k4 e estima x(0.1)
        System.out.println("\n(c) RK4 PARA SISTEMAS (1º passo: t = 0.0 -> t = 0.1):");
        double[] k1 = oscilador.avaliar(0.0, estadoInicialSis);
        double[] k2 = oscilador.avaliar(0.0 + hSis / 2.0, new double[]{estadoInicialSis[0] + (hSis / 2.0) * k1[0], estadoInicialSis[1] + (hSis / 2.0) * k1[1]});
        double[] k3 = oscilador.avaliar(0.0 + hSis / 2.0, new double[]{estadoInicialSis[0] + (hSis / 2.0) * k2[0], estadoInicialSis[1] + (hSis / 2.0) * k2[1]});
        double[] k4 = oscilador.avaliar(0.0 + hSis,       new double[]{estadoInicialSis[0] + hSis * k3[0],         estadoInicialSis[1] + hSis * k3[1]});

        System.out.printf("k1 = [%.6f, %.6f]%n", k1[0], k1[1]);
        System.out.printf("k2 = [%.6f, %.6f]%n", k2[0], k2[1]);
        System.out.printf("k3 = [%.6f, %.6f]%n", k3[0], k3[1]);
        System.out.printf("k4 = [%.6f, %.6f]%n", k4[0], k4[1]);
        System.out.printf("Estimativa RK4 em t=0.1 -> x(0.1) = %.9f | x'(0.1) = %.9f%n", sisRK4[1][0], sisRK4[1][1]);

        // (d) Comparação com a solução exata: x(t) = cos(2t)
        System.out.println("\n(d) COMPARAÇÃO COM A SOLUÇÃO EXATA:");
        double exatoX01 = Math.cos(2.0 * 0.1);
        double exatoX02 = Math.cos(2.0 * 0.2);

        System.out.printf("Em t=0.1 -> Exato x(0.1): %.9f | RK4: %.9f | Erro RK4: %.3e%n",
                exatoX01, sisRK4[1][0], Math.abs(exatoX01 - sisRK4[1][0]));
        System.out.printf("Em t=0.2 -> Exato x(0.2): %.9f | Euler: %.9f | Erro Euler: %.3e%n",
                exatoX02, sisEuler[2][0], Math.abs(exatoX02 - sisEuler[2][0]));

        // MENU 6 - APLICAÇÃO: GRADIENTE DESCENDENTE VIA EULER
        cabecalho("MENU 6 - APLICAÇÃO: GRADIENTE DESCENDENTE VIA EULER");

        /*
         QUANDO SUBSTITUIR AQUI:
         Apenas se a questão pedir ajuste de reta (regressão linear y = w*x + b)
         usando Gradiente Descendente com passo h (taxa de aprendizado).
         */

        double[] dadosX = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] dadosY = {3.0, 5.0, 7.0, 9.0, 11.0}; // Relação exata: y = 2x + 1
        double taxaAprendizado = 0.05;
        int iteracoes = 1000;

        double[] parametros = MetodosEDO.gradienteDescendenteEuler(dadosX, dadosY, taxaAprendizado, iteracoes);

        System.out.println("Relação esperada : y = 2.000000000 * x + 1.000000000");
        System.out.println("Taxa (passo h)   : " + taxaAprendizado);
        System.out.println("Iterações        : " + iteracoes);
        System.out.println("Peso (w) obtido  : " + formatar(parametros[0]));
        System.out.println("Viés (b) obtido  : " + formatar(parametros[1]));

        // ============================================================
        // MENU 7 - IMPRESSÃO DOS PESOS DE BUTCHER (COEFICIENTES)
        // ============================================================

        cabecalho("MENU 7 - IMPRESSÃO DOS PESOS DE BUTCHER (COEFICIENTES)");

        // ------------------------------------------------------------
        // 1. MÉTODO DE EULER
        // ------------------------------------------------------------

        System.out.println("\n1. MÉTODO DE EULER");
        double[] pesosEuler = {1};
        imprimirPesos("Euler (k1)", pesosEuler);

        // ------------------------------------------------------------
        // 2. MÉTODOS DE RUNGE-KUTTA DE 2ª ORDEM (RK2)
        // ------------------------------------------------------------

        System.out.println("\n2. MÉTODOS DE RUNGE-KUTTA DE 2ª ORDEM (RK2)");

        double[] pesosHeun = {0.5, 0.5};
        imprimirPesos("RK2 - Heun (k1, k2)", pesosHeun);

        double[] pesosPontoMedio = {0, 1};
        imprimirPesos("RK2 - Ponto Médio (k1, k2)", pesosPontoMedio);

        double[] pesosRalston = {0.25, 0.75};
        imprimirPesos("RK2 - Ralston (k1, k2)", pesosRalston);

        // ------------------------------------------------------------
        // 3. MÉTODO DE RUNGE-KUTTA DE 4ª ORDEM (RK4)
        // ------------------------------------------------------------

        System.out.println("\n3. MÉTODO DE RUNGE-KUTTA DE 4ª ORDEM (RK4)");

        // Considerando o fator h/6
        double[] pesosRK4 = {1, 2, 2, 1};
        imprimirPesos("RK4 (k1, k2, k3, k4 com fator h/6)", pesosRK4);

        // ============================================================
        // FIM
        // ============================================================

        cabecalho("FIM DOS CÁLCULOS");
    }

    // ================================================================
    // MÉTODOS AUXILIARES PARA ORGANIZAR A IMPRESSÃO
    // ================================================================

    public static void cabecalho(String titulo) {
        System.out.println("\n==============================================");
        System.out.println(titulo);
        System.out.println("==============================================");
    }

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

    public static String formatar(double valor) {
        return String.format("%.9f", valor);
    }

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