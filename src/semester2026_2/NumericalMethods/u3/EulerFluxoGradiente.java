package semester2026_2.NumericalMethods.u3;
import java.util.Locale;
public class EulerFluxoGradiente {

    // Conjunto de dados do problema de regressão linear
    private static final double[] X = {1.0, 2.0, 3.0, 4.0, 5.0};
    private static final double[] Y = {2.1, 3.9, 6.2, 7.8, 10.1};

    /**
     * Calcula a função de perda (Erro Quadrático Médio dividido por 2).
     *
     * @param theta Vetor de parâmetros [w, b]
     * @return Valor escalar da perda L(w, b)
     */
    public static double perda(double[] theta) {
        double w = theta[0];
        double b = theta[1];
        double somaQuadrados = 0.0;

        for (int i = 0; i < X.length; i++) {
            double erro = (w * X[i] + b) - Y[i];
            somaQuadrados += erro * erro;
        }

        return (somaQuadrados / X.length) / 2.0;
    }

    /**
     * Calcula o vetor gradiente da função de perda em relação a w e b.
     *
     * @param theta Vetor de parâmetros [w, b]
     * @return Vetor gradiente [dL/dw, dL/db]
     */
    public static double[] gradiente(double[] theta) {
        double w = theta[0];
        double b = theta[1];
        double somaGradW = 0.0;
        double somaGradB = 0.0;

        for (int i = 0; i < X.length; i++) {
            double r = (w * X[i] + b) - Y[i];
            somaGradW += r * X[i];
            somaGradB += r;
        }

        return new double[]{
                somaGradW / X.length,
                somaGradB / X.length
        };
    }

    /**
     * Integra a EDO do fluxo de gradiente pelo método de Euler explícito
     * e imprime a evolução e os resultados finais no console.
     *
     * @param theta0  Condição inicial [w0, b0]
     * @param h       Tamanho do passo (taxa de aprendizado)
     * @param nPassos Número total de iterações de Euler
     */
    public static void eulerFluxoGradiente(double[] theta0, double h, int nPassos) {
        Locale.setDefault(Locale.US);

        double[] theta = new double[]{theta0[0], theta0[1]};
        double[] historico = new double[nPassos + 1];
        historico[0] = perda(theta);

        System.out.println("==================================================================");
        System.out.printf("Fluxo de Gradiente via Euler | h = %.2f | Passos = %d%n", h, nPassos);
        System.out.printf("Inicial (k = 0)   -> w = %.4f, b = %.4f, L = %.3e%n",
                theta[0], theta[1], historico[0]);

        // Passo de Euler: theta_{k+1} = theta_k + h * (-gradiente(theta_k))
        for (int k = 0; k < nPassos; k++) {
            double[] grad = gradiente(theta);

            theta[0] = theta[0] + h * (-grad[0]);
            theta[1] = theta[1] + h * (-grad[1]);

            double lossAtual = perda(theta);
            historico[k + 1] = lossAtual;

            if ((k + 1) % 50 == 0 && (k + 1) < nPassos) {
                System.out.printf("Passo   (k = %-3d) -> w = %.4f, b = %.4f, L = %.3e%n",
                        (k + 1), theta[0], theta[1], lossAtual);
            }
        }

        System.out.printf("Final   (k = %d) -> w = %.4f, b = %.4f, L = %.3e%n",
                nPassos, theta[0], theta[1], historico[nPassos]);
        System.out.printf("Resumo: h = %.2f -> w = %.4f, b = %.4f, L = %.3e%n",
                h, theta[0], theta[1], historico[nPassos]);
        System.out.println("==================================================================\n");
    }
}