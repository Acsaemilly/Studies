
package semester2026_2.NumericalMethods;

import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;

public class IntegracaoNumerica {

    public double somaRiemann(DoubleUnaryOperator f, double a, double b, int n, double t) {
        double h = (b - a) / n;
        double soma = 0.0;

        for (int i = 0; i < n; i++) {
            double x = a + (i + t) * h;
            soma += f.applyAsDouble(x);
        }

        return h * soma;
    }

    public double trapezioSimples(DoubleUnaryOperator f, double a, double b) {
        double h = b - a;

        return (h / 2.0) * (f.applyAsDouble(a) + f.applyAsDouble(b));
    }

    public double trapezioRepetida(DoubleUnaryOperator f, double a, double b, int n) {
        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);

        for (int i = 1; i < n; i++) {
            soma += 2.0 * f.applyAsDouble(a + i * h);
        }

        return (h / 2.0) * soma;
    }

    public double trapezioTabelado(double[] y, double h) {
        int n = y.length - 1;
        double soma = y[0] + y[n];

        for (int i = 1; i < n; i++) {
            soma += 2.0 * y[i];
        }

        return (h / 2.0) * soma;
    }

    public double trapezioPassoVariavel(double[] x, double[] y) {
        double area = 0.0;

        for (int i = 0; i < x.length - 1; i++) {
            area += ((x[i + 1] - x[i]) * (y[i] + y[i + 1])) / 2.0;
        }

        return area;
    }

    public double simpson13Simples(DoubleUnaryOperator f, double a, double b) {
        double h = (b - a) / 2.0;

        return (h / 3.0) * (
                f.applyAsDouble(a)
                        + 4.0 * f.applyAsDouble(a + h)
                        + f.applyAsDouble(b)
        );
    }

    public double simpson13Repetida(DoubleUnaryOperator f, double a, double b, int n) {
        if (n <= 0 || n % 2 != 0) {
            throw new IllegalArgumentException("Simpson 1/3 exige n positivo e par.");
        }

        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            soma += (i % 2 == 1 ? 4.0 : 2.0) * f.applyAsDouble(x);
        }

        return (h / 3.0) * soma;
    }

    public double simpson13Tabelado(double[] y, double h) {
        int n = y.length - 1;

        if (n <= 0 || n % 2 != 0) {
            throw new IllegalArgumentException("Simpson 1/3 exige quantidade positiva e par de subintervalos.");
        }

        double soma = y[0] + y[n];

        for (int i = 1; i < n; i++) {
            soma += (i % 2 == 1 ? 4.0 : 2.0) * y[i];
        }

        return (h / 3.0) * soma;
    }

    public double simpson38Simples(DoubleUnaryOperator f, double a, double b) {
        double h = (b - a) / 3.0;

        return (3.0 * h / 8.0) * (
                f.applyAsDouble(a)
                        + 3.0 * f.applyAsDouble(a + h)
                        + 3.0 * f.applyAsDouble(a + 2.0 * h)
                        + f.applyAsDouble(b)
        );
    }

    public double simpson38Repetida(DoubleUnaryOperator f, double a, double b, int n) {
        if (n <= 0 || n % 3 != 0) {
            throw new IllegalArgumentException("Simpson 3/8 exige n positivo e múltiplo de 3.");
        }

        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);

        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            soma += (i % 3 == 0 ? 2.0 : 3.0) * f.applyAsDouble(x);
        }

        return (3.0 * h / 8.0) * soma;
    }

    public double simpson38Tabelado(double[] y, double h) {
        int n = y.length - 1;

        if (n <= 0 || n % 3 != 0) {
            throw new IllegalArgumentException("Simpson 3/8 exige quantidade positiva e múltipla de 3 de subintervalos.");
        }

        double soma = y[0] + y[n];

        for (int i = 1; i < n; i++) {
            soma += (i % 3 == 0 ? 2.0 : 3.0) * y[i];
        }

        return (3.0 * h / 8.0) * soma;
    }

    public double simpsonCombinado(double[] y, double h) {
        int n = y.length - 1;

        if (n < 2) {
            throw new IllegalArgumentException("Exige pelo menos 2 subintervalos.");
        }

        if (n % 2 == 0) {
            return simpson13Tabelado(y, h);
        }

        if (n == 3) {
            return simpson38Tabelado(y, h);
        }

        double parte38 = (3.0 * h / 8.0) *
                (y[0] + 3.0 * y[1] + 3.0 * y[2] + y[3]);

        double[] resto = Arrays.copyOfRange(y, 3, y.length);

        return parte38 + simpson13Tabelado(resto, h);
    }
}
