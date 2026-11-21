package semester2026_2.NumericalMethods.u3;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.DoubleUnaryOperator;

public class MetodosEDO {

    /**
     * Interface funcional para uma EDO escalar: dy/dt = f(t, y).
     */
    @FunctionalInterface
    public interface EDO {
        double avaliar(double t, double y);
    }

    /**
     * Interface funcional para um sistema de EDOs vetorial: dy/dt = f(t, y).
     */
    @FunctionalInterface
    public interface SistemaEDO {
        double[] avaliar(double t, double[] y);
    }

    // =========================================================================
    // 1. MÉTODO DE EULER EXPLÍCITO (Escalar e Vetorial)
    // =========================================================================

    /**
     * Resolve uma EDO escalar pelo Método de Euler explícito e imprime todos os passos.
     *
     * @param f  Função f(t, y) da equação diferencial
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Condição inicial y(a)
     * @param n  Número de subintervalos (passos)
     */
    public static void euler(EDO f, double a, double b, double y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        // Equivale a: h = (b - a) / n
        double h = (b - a) / n;

        // Equivale a: t = np.linspace(a, b, n + 1) e y = np.zeros(n + 1)
        double[] t = new double[n + 1];
        double[] y = new double[n + 1];
        t[0] = a;
        y[0] = y0;

        System.out.println("==========================================================================");
        System.out.printf("Método de Euler (Escalar) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %.6f (inicial)%n", 0, t[0], y[0]);

        // Laço principal: y[k+1] = y[k] + h * f(t[k], y[k])
        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;
            double inclinacao = f.avaliar(t[k], y[k]);
            y[k + 1] = y[k] + h * inclinacao;

            System.out.printf("k = %2d | t = %.4f | f(t,y) = %.4f | y = %.6f%n",
                    (k + 1), t[k + 1], inclinacao, y[k + 1]);
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %.6f%n", b, y[n]);
        System.out.println("==========================================================================\n");
    }

    /**
     * Sobrecarga do Método de Euler para sistemas de EDOs (equivale a y0 vetorial no NumPy).
     *
     * @param f  Função vetorial f(t, y) do sistema de equações
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Vetor de condições iniciais
     * @param n  Número de subintervalos (passos)
     */
    public static void euler(SistemaEDO f, double a, double b, double[] y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        double h = (b - a) / n;
        int dim = y0.length;

        // Equivale a: y = np.zeros((n + 1,) + np.shape(y0)); y[0] = y0
        double[] t = new double[n + 1];
        double[][] y = new double[n + 1][dim];
        t[0] = a;
        System.arraycopy(y0, 0, y[0], 0, dim);

        System.out.println("==========================================================================");
        System.out.printf("Método de Euler (Sistema) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %s (inicial)%n", 0, t[0], Arrays.toString(y[0]));

        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;
            double[] k1 = f.avaliar(t[k], y[k]);

            for (int j = 0; j < dim; j++) {
                y[k + 1][j] = y[k][j] + h * k1[j];
            }

            System.out.printf("k = %2d | t = %.4f | y = %s%n", (k + 1), t[k + 1], Arrays.toString(y[k + 1]));
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %s%n", b, Arrays.toString(y[n]));
        System.out.println("==========================================================================\n");
    }

    // =========================================================================
    // 2. MÉTODO DE HEUN / EULER MELHORADO (Escalar e Vetorial)
    // =========================================================================

    /**
     * Resolve uma EDO escalar pelo Método de Heun (preditor-corretor) e imprime todos os passos.
     *
     * @param f  Função f(t, y) da equação diferencial
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Condição inicial y(a)
     * @param n  Número de subintervalos (passos)
     */
    public static void heun(EDO f, double a, double b, double y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        // Equivale a: h = (b - a) / n
        double h = (b - a) / n;

        // Equivale a: t = np.linspace(a, b, n + 1) e y = np.zeros(n + 1)
        double[] t = new double[n + 1];
        double[] y = new double[n + 1];
        t[0] = a;
        y[0] = y0;

        System.out.println("==========================================================================");
        System.out.printf("Método de Heun (Escalar) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %.6f (inicial)%n", 0, t[0], y[0]);

        // Laço principal: calcula inclinação inicial (k1) e inclinação prevista (k2)
        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;

            double k1 = f.avaliar(t[k], y[k]);                  // Inclinação no início do passo
            double k2 = f.avaliar(t[k] + h, y[k] + h * k1);      // Inclinação no ponto preditor
            y[k + 1] = y[k] + (h / 2.0) * (k1 + k2);             // Correção pela média das inclinações

            System.out.printf("k = %2d | t = %.4f | k1 = %.4f | k2 = %.4f | y = %.6f%n",
                    (k + 1), t[k + 1], k1, k2, y[k + 1]);
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %.6f%n", b, y[n]);
        System.out.println("==========================================================================\n");
    }

    /**
     * Sobrecarga do Método de Heun para sistemas de EDOs (equivale a y0 vetorial no NumPy).
     *
     * @param f  Função vetorial f(t, y) do sistema de equações
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Vetor de condições iniciais
     * @param n  Número de subintervalos (passos)
     */
    public static void heun(SistemaEDO f, double a, double b, double[] y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        double h = (b - a) / n;
        int dim = y0.length;

        double[] t = new double[n + 1];
        double[][] y = new double[n + 1][dim];
        t[0] = a;
        System.arraycopy(y0, 0, y[0], 0, dim);

        System.out.println("==========================================================================");
        System.out.printf("Método de Heun (Sistema) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %s (inicial)%n", 0, t[0], Arrays.toString(y[0]));

        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;

            double[] k1 = f.avaliar(t[k], y[k]);

            // Estado preditor: yPred = y[k] + h * k1
            double[] yPred = new double[dim];
            for (int j = 0; j < dim; j++) {
                yPred[j] = y[k][j] + h * k1[j];
            }

            double[] k2 = f.avaliar(t[k] + h, yPred);

            // Passo corretor: y[k+1] = y[k] + (h / 2) * (k1 + k2)
            for (int j = 0; j < dim; j++) {
                y[k + 1][j] = y[k][j] + (h / 2.0) * (k1[j] + k2[j]);
            }

            System.out.printf("k = %2d | t = %.4f | y = %s%n", (k + 1), t[k + 1], Arrays.toString(y[k + 1]));
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %s%n", b, Arrays.toString(y[n]));
        System.out.println("==========================================================================\n");
    }

    // =========================================================================
    // 3. MÉTODO DE RUNGE-KUTTA DE 4ª ORDEM - RK4 (Escalar e Vetorial)
    // =========================================================================

    /**
     * Resolve uma EDO escalar pelo método de Runge-Kutta de 4ª ordem (RK4)
     * e imprime todos os passos e inclinações no console.
     *
     * @param f  Função f(t, y) da equação diferencial
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Condição inicial y(a)
     * @param n  Número de subintervalos (passos)
     */
    public static void rk4(EDO f, double a, double b, double y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        // Equivale a: h = (b - a) / n
        double h = (b - a) / n;

        // Equivale a: t = np.linspace(a, b, n + 1) e y = np.zeros(n + 1)
        double[] t = new double[n + 1];
        double[] y = new double[n + 1];
        t[0] = a;
        y[0] = y0;

        System.out.println("==========================================================================");
        System.out.printf("Método RK4 (Escalar) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %.6f (inicial)%n", 0, t[0], y[0]);

        // Laço principal do RK4: calcula 4 inclinações ponderadas por passo
        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;

            double k1 = f.avaliar(t[k], y[k]);                             // Inclinação no início do intervalo
            double k2 = f.avaliar(t[k] + h / 2.0, y[k] + (h / 2.0) * k1);    // Inclinação no ponto médio (via k1)
            double k3 = f.avaliar(t[k] + h / 2.0, y[k] + (h / 2.0) * k2);    // Inclinação no ponto médio (via k2)
            double k4 = f.avaliar(t[k] + h, y[k] + h * k3);                // Inclinação no final do intervalo

            // Média ponderada: y[k+1] = y[k] + (h / 6) * (k1 + 2*k2 + 2*k3 + k4)
            y[k + 1] = y[k] + (h / 6.0) * (k1 + 2.0 * k2 + 2.0 * k3 + k4);

            System.out.printf("k = %2d | t = %.4f | k1=%.3f k2=%.3f k3=%.3f k4=%.3f | y = %.6f%n",
                    (k + 1), t[k + 1], k1, k2, k3, k4, y[k + 1]);
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %.6f%n", b, y[n]);
        System.out.println("==========================================================================\n");
    }

    /**
     * Sobrecarga do RK4 para sistemas de EDOs (equivale a y0 vetorial no NumPy).
     *
     * @param f  Função vetorial f(t, y) do sistema de equações
     * @param a  Tempo inicial
     * @param b  Tempo final
     * @param y0 Vetor de condições iniciais
     * @param n  Número de subintervalos (passos)
     */
    public static void rk4(SistemaEDO f, double a, double b, double[] y0, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: o número de passos (n) deve ser maior que zero.");
            return;
        }

        double h = (b - a) / n;
        int dim = y0.length;

        // Equivale a: y = np.zeros((n + 1,) + np.shape(y0)); y[0] = y0
        double[] t = new double[n + 1];
        double[][] y = new double[n + 1][dim];
        t[0] = a;
        System.arraycopy(y0, 0, y[0], 0, dim);

        System.out.println("==========================================================================");
        System.out.printf("Método RK4 (Sistema) | Intervalo: [%.2f, %.2f] | n = %d | h = %.4f%n", a, b, n, h);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("k = %2d | t = %.4f | y = %s (inicial)%n", 0, t[0], Arrays.toString(y[0]));

        for (int k = 0; k < n; k++) {
            t[k + 1] = a + (k + 1) * h;

            double[] k1 = f.avaliar(t[k], y[k]);

            double[] yTemp2 = new double[dim];
            for (int j = 0; j < dim; j++) {
                yTemp2[j] = y[k][j] + (h / 2.0) * k1[j];
            }
            double[] k2 = f.avaliar(t[k] + h / 2.0, yTemp2);

            double[] yTemp3 = new double[dim];
            for (int j = 0; j < dim; j++) {
                yTemp3[j] = y[k][j] + (h / 2.0) * k2[j];
            }
            double[] k3 = f.avaliar(t[k] + h / 2.0, yTemp3);

            double[] yTemp4 = new double[dim];
            for (int j = 0; j < dim; j++) {
                yTemp4[j] = y[k][j] + h * k3[j];
            }
            double[] k4 = f.avaliar(t[k] + h, yTemp4);

            for (int j = 0; j < dim; j++) {
                y[k + 1][j] = y[k][j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }

            System.out.printf("k = %2d | t = %.4f | y = %s%n", (k + 1), t[k + 1], Arrays.toString(y[k + 1]));
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("Resultado final em t = %.2f: y = %s%n", b, Arrays.toString(y[n]));
        System.out.println("==========================================================================\n");
    }

    // =========================================================================
    // 4. TESTE COMPARATIVO (y' = y - t² + 1, y(0) = 0.5)
    // =========================================================================

    /**
     * Executa o benchmark comparando o erro absoluto em t = 2.0 entre Euler,
     * Heun e RK4 em relação à solução analítica exata y(t) = (t + 1)² - 0.5 * e^t.
     */
    public static void testarComparacao() {
        Locale.setDefault(Locale.US);

        // Definição da EDO: y' = y - t^2 + 1
        EDO f = (t, y) -> y - Math.pow(t, 2) + 1.0;

        // Solução exata: y(t) = (t + 1)^2 - 0.5 * e^t
        DoubleUnaryOperator exata = t -> Math.pow(t + 1.0, 2) - 0.5 * Math.exp(t);

        double a = 0.0;
        double b = 2.0;
        double y0 = 0.5;
        int n = 10;
        double h = (b - a) / n;

        double yEuler = y0;
        double yHeun = y0;
        double yRk4 = y0;

        for (int k = 0; k < n; k++) {
            double tk = a + k * h;

            // Passo Euler
            yEuler = yEuler + h * f.avaliar(tk, yEuler);

            // Passo Heun
            double h1 = f.avaliar(tk, yHeun);
            double h2 = f.avaliar(tk + h, yHeun + h * h1);
            yHeun = yHeun + (h / 2.0) * (h1 + h2);

            // Passo RK4
            double r1 = f.avaliar(tk, yRk4);
            double r2 = f.avaliar(tk + h / 2.0, yRk4 + (h / 2.0) * r1);
            double r3 = f.avaliar(tk + h / 2.0, yRk4 + (h / 2.0) * r2);
            double r4 = f.avaliar(tk + h, yRk4 + h * r3);
            yRk4 = yRk4 + (h / 6.0) * (r1 + 2.0 * r2 + 2.0 * r3 + r4);
        }

        double valorExato = exata.applyAsDouble(b);

        System.out.println("==========================================================================");
        System.out.println("Comparação de Erro em t = 2.0 (y' = y - t² + 1, n = 10, h = 0.2)");
        System.out.printf("Solução exata y(2.0) = %.6f%n", valorExato);
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-6s erro em t=2: %.2e  (y_aprox = %.6f)%n", "euler", Math.abs(valorExato - yEuler), yEuler);
        System.out.printf("%-6s erro em t=2: %.2e  (y_aprox = %.6f)%n", "heun", Math.abs(valorExato - yHeun), yHeun);
        System.out.printf("%-6s erro em t=2: %.2e  (y_aprox = %.6f)%n", "rk4", Math.abs(valorExato - yRk4), yRk4);
        System.out.println("==========================================================================\n");
    }
}