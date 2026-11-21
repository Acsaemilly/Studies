package semester2026_2.NumericalMethods.u3;

import java.util.Locale;

public class EulerSistemaSIR {

    /**
     * Interface funcional que representa um sistema de EDOs vetorial: dy/dt = f(t, y).
     * Permite passar qualquer sistema de equações usando expressões lambda em Java.
     */
    @FunctionalInterface
    public interface SistemaEDO {
        double[] avaliar(double t, double[] y);
    }

    /**
     * Define as equações diferenciais do modelo epidemiológico SIR:
     * dS/dt = -beta * S * I
     * dI/dt =  beta * S * I - gamma * I
     * dR/dt =  gamma * I
     *
     * @param t     Instante de tempo atual
     * @param y     Vetor de estado [S, I, R]
     * @param beta  Taxa de transmissão
     * @param gamma Taxa de recuperação
     * @return Vetor com as derivadas [dS/dt, dI/dt, dR/dt]
     */
    public static double[] sir(double t, double[] y, double beta, double gamma) {
        double S = y[0];
        double I = y[1];
        double R = y[2];

        double dS = -beta * S * I;
        double dI = beta * S * I - gamma * I;
        double dR = gamma * I;

        return new double[]{dS, dI, dR};
    }

    /**
     * Método genérico de Euler explícito para sistemas de EDOs.
     * Equivale a: euler_sistema(f, t0, tf, y0, h, *args)
     *
     * @param f  Função vetorial do sistema de EDOs
     * @param t0 Tempo inicial
     * @param tf Tempo final
     * @param y0 Vetor de condições iniciais
     * @param h  Tamanho do passo de integração
     */
    public static void eulerSistema(SistemaEDO f, double t0, double tf, double[] y0, double h) {
        Locale.setDefault(Locale.US);

        if (h <= 0 || tf <= t0) {
            System.out.println("Erro: Verifique se h > 0 e tf > t0.");
            return;
        }

        // Equivale a: n = int(round((tf - t0) / h))
        int n = (int) Math.round((tf - t0) / h);
        int dim = y0.length;

        // Equivale a: t = t0 + h * np.arange(n + 1)
        double[] t = new double[n + 1];
        for (int k = 0; k <= n; k++) {
            t[k] = t0 + k * h;
        }

        // Equivale a: Y = np.zeros((n + 1, len(y0))); Y[0] = y0
        double[][] Y = new double[n + 1][dim];
        System.arraycopy(y0, 0, Y[0], 0, dim);

        // Laço principal do método de Euler vetorial: Y[k+1] = Y[k] + h * f(t[k], Y[k])
        for (int k = 0; k < n; k++) {
            double[] derivadas = f.avaliar(t[k], Y[k]);
            for (int j = 0; j < dim; j++) {
                Y[k + 1][j] = Y[k][j] + h * derivadas[j];
            }
        }

        // Impressão dos resultados no console
        System.out.println("======================================================================");
        System.out.printf("Sistema de EDOs via Método de Euler | Intervalo: [%.2f, %.2f] | h = %.3f | Passos (n) = %d%n",
                t0, tf, h, n);
        System.out.println("----------------------------------------------------------------------");

        // Exibe pontos de verificação (início, 25%, 50%, 75% e fim) para não poluir o console quando h é muito pequeno
        int[] checkpoints = {0, n / 4, n / 2, (3 * n) / 4, n};
        for (int idx : checkpoints) {
            if (dim == 3) {
                System.out.printf("t = %6.2f | S = %.4f | I = %.4f | R = %.4f%n",
                        t[idx], Y[idx][0], Y[idx][1], Y[idx][2]);
            } else {
                System.out.printf("t = %6.2f | y[0] = %.4f%n", t[idx], Y[idx][0]);
            }
        }

        // Se for o sistema SIR (3 compartimentos), calcula o pico de I e o mínimo de S
        if (dim == 3) {
            // Equivale a: k = np.argmax(Y[:, 1])
            int kPico = 0;
            for (int k = 1; k <= n; k++) {
                if (Y[k][1] > Y[kPico][1]) {
                    kPico = k;
                }
            }

            // Equivale a: Y[:, 0].min()
            double minS = Y[0][0];
            for (int k = 1; k <= n; k++) {
                if (Y[k][0] < minS) {
                    minS = Y[k][0];
                }
            }

            System.out.println("----------------------------------------------------------------------");
            System.out.printf("Resumo: h = %6.3f: pico I = %.4f em t = %.2f h; min S = %.4f%n",
                    h, Y[kPico][1], t[kPico], minS);
        }

        System.out.println("======================================================================\n");
    }

    /**
     * Sobrecarga direta para o modelo SIR, passando beta e gamma sem precisar escrever lambda na chamada.
     */
    public static void eulerSistemaSIR(double t0, double tf, double[] y0, double h, double beta, double gamma) {
        eulerSistema((t, y) -> sir(t, y, beta, gamma), t0, tf, y0, h);
    }
}
