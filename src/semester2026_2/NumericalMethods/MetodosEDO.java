package semester2026_2.NumericalMethods;

import java.util.function.DoubleBinaryOperator;

public class MetodosEDO {

    // Interface funcional para sistemas de EDOs: y' = F(t, y)
    @FunctionalInterface
    public interface SistemaEDO {
        double[] avaliar(double t, double[] y);
    }

    // 1. Método de Euler (Explícito)
    public static double[] euler(DoubleBinaryOperator f, double a, double b, double y0, int n) {
        double h = (b - a) / n;
        double[] y = new double[n + 1];
        y[0] = y0;
        for (int k = 0; k < n; k++) {
            double t = a + k * h; // Evita acúmulo de erro de arredondamento em t
            y[k + 1] = y[k] + h * f.applyAsDouble(t, y[k]);
        }
        return y;
    }

    // 2. RK2 - Método de Heun (Euler Melhorado)
    public static double[] rk2Heun(DoubleBinaryOperator f, double a, double b, double y0, int n) {
        double h = (b - a) / n;
        double[] y = new double[n + 1];
        y[0] = y0;
        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double k1 = f.applyAsDouble(t, y[k]);
            double k2 = f.applyAsDouble(t + h, y[k] + h * k1);
            y[k + 1] = y[k] + (h / 2.0) * (k1 + k2);
        }
        return y;
    }

    // 3. RK2 - Método do Ponto Médio
    public static double[] rk2PontoMedio(DoubleBinaryOperator f, double a, double b, double y0, int n) {
        double h = (b - a) / n;
        double[] y = new double[n + 1];
        y[0] = y0;
        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double k1 = f.applyAsDouble(t, y[k]);
            double k2 = f.applyAsDouble(t + h / 2.0, y[k] + (h / 2.0) * k1);
            y[k + 1] = y[k] + h * k2;
        }
        return y;
    }

    // 4. RK2 - Método de Ralston
    public static double[] rk2Ralston(DoubleBinaryOperator f, double a, double b, double y0, int n) {
        double h = (b - a) / n;
        double[] y = new double[n + 1];
        y[0] = y0;
        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double k1 = f.applyAsDouble(t, y[k]);
            double k2 = f.applyAsDouble(t + (2.0 / 3.0) * h, y[k] + (2.0 / 3.0) * h * k1);
            y[k + 1] = y[k] + h * (0.25 * k1 + 0.75 * k2);
        }
        return y;
    }

    // 5. Método de Runge-Kutta de 4ª Ordem (RK4)
    public static double[] rk4(DoubleBinaryOperator f, double a, double b, double y0, int n) {
        double h = (b - a) / n;
        double[] y = new double[n + 1];
        y[0] = y0;
        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double k1 = f.applyAsDouble(t, y[k]);
            double k2 = f.applyAsDouble(t + h / 2.0, y[k] + (h / 2.0) * k1);
            double k3 = f.applyAsDouble(t + h / 2.0, y[k] + (h / 2.0) * k2);
            double k4 = f.applyAsDouble(t + h, y[k] + h * k3);
            y[k + 1] = y[k] + (h / 6.0) * (k1 + 2.0 * k2 + 2.0 * k3 + k4);
        }
        return y;
    }

    // 6. Euler para Sistemas de EDOs (ex: Modelo SIR)
    public static double[][] eulerSistema(SistemaEDO F, double a, double b, double[] y0, int n) {
        double h = (b - a) / n;
        int m = y0.length;
        double[][] Y = new double[n + 1][m];
        System.arraycopy(y0, 0, Y[0], 0, m);

        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double[] dy = F.avaliar(t, Y[k]);
            for (int j = 0; j < m; j++) {
                Y[k + 1][j] = Y[k][j] + h * dy[j];
            }
        }
        return Y;
    }

    // 7. RK4 para Sistemas de EDOs (todas as componentes de k1 antes de k2, etc.)
    public static double[][] rk4Sistema(SistemaEDO F, double a, double b, double[] y0, int n) {
        double h = (b - a) / n;
        int m = y0.length;
        double[][] Y = new double[n + 1][m];
        System.arraycopy(y0, 0, Y[0], 0, m);

        for (int k = 0; k < n; k++) {
            double t = a + k * h;
            double[] yk = Y[k];

            double[] k1 = F.avaliar(t, yk);
            double[] yTemp = new double[m];

            for (int j = 0; j < m; j++) yTemp[j] = yk[j] + (h / 2.0) * k1[j];
            double[] k2 = F.avaliar(t + h / 2.0, yTemp);

            for (int j = 0; j < m; j++) yTemp[j] = yk[j] + (h / 2.0) * k2[j];
            double[] k3 = F.avaliar(t + h / 2.0, yTemp);

            for (int j = 0; j < m; j++) yTemp[j] = yk[j] + h * k3[j];
            double[] k4 = F.avaliar(t + h, yTemp);

            for (int j = 0; j < m; j++) {
                Y[k + 1][j] = yk[j] + (h / 6.0) * (k1[j] + 2.0 * k2[j] + 2.0 * k3[j] + k4[j]);
            }
        }
        return Y;
    }

    // 8. Aplicação: Gradiente Descendente via Euler (Regressão Linear y = wx + b)
    public static double[] gradienteDescendenteEuler(double[] x, double[] y, double h, int passos) {
        double w = 0.0, b = 0.0;
        int n = x.length;
        for (int k = 0; k < passos; k++) {
            double gradW = 0.0, gradB = 0.0;
            for (int i = 0; i < n; i++) {
                double r = (w * x[i] + b) - y[i];
                gradW += r * x[i];
                gradB += r;
            }
            w = w - h * (gradW / n);
            b = b - h * (gradB / n);
        }
        return new double[]{w, b};
    }

    public static void main(String[] args) {
        // Exemplo dos slides: y' = y - t^2 + 1, y(0) = 0.5, t em [0, 2], n = 10 (h = 0.2)
        DoubleBinaryOperator f = (t, y) -> y - t * t + 1.0;
        double exato = Math.pow(2.0 + 1.0, 2) - 0.5 * Math.exp(2.0); // ≈ 5.3054720

        System.out.printf("Exato em t=2:       %.7f%n", exato);
        System.out.printf("Euler:              %.7f%n", euler(f, 0, 2, 0.5, 10)[10]);
        System.out.printf("RK2 (Heun):         %.7f%n", rk2Heun(f, 0, 2, 0.5, 10)[10]);
        System.out.printf("RK2 (Ponto Médio):  %.7f%n", rk2PontoMedio(f, 0, 2, 0.5, 10)[10]);
        System.out.printf("RK2 (Ralston):      %.7f%n", rk2Ralston(f, 0, 2, 0.5, 10)[10]);
        System.out.printf("RK4:                %.7f%n", rk4(f, 0, 2, 0.5, 10)[10]);

        // Exemplo SIR (beta = 0.5, gamma = 0.1, h = 1h, t em [0, 60])
        double beta = 0.5, gamma = 0.1;
        SistemaEDO sir = (t, y) -> new double[]{
            -beta * y[0] * y[1],
             beta * y[0] * y[1] - gamma * y[1],
             gamma * y[1]
        };
        double[][] resSIR = eulerSistema(sir, 0, 60, new double[]{0.99, 0.01, 0.0}, 60);
        System.out.printf("SIR Euler t=1h -> S=%.5f, I=%.5f, R=%.5f%n", resSIR[1][0], resSIR[1][1], resSIR[1][2]);
    }
}