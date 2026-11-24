package semester2026_2.NumericalMethods;

import java.util.function.DoubleUnaryOperator;

public class IntegracaoNumerica {

    // 1. Soma de Riemann (t = 0.0 esquerda, 0.5 ponto médio, 1.0 direita)
    public static double somaRiemann(DoubleUnaryOperator f, double a, double b, int n, double t) {
        double h = (b - a) / n;
        double soma = 0.0;
        for (int i = 0; i < n; i++) {
            double x = a + (i + t) * h;
            soma += f.applyAsDouble(x);
        }
        return h * soma;
    }

    // 2. Regra do Trapézio Simples
    public static double trapezioSimples(DoubleUnaryOperator f, double a, double b) {
        double h = b - a;
        return (h / 2.0) * (f.applyAsDouble(a) + f.applyAsDouble(b));
    }

    // 3. Regra do Trapézio Repetida (Função f)
    public static double trapezioRepetida(DoubleUnaryOperator f, double a, double b, int n) {
        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);
        for (int i = 1; i < n; i++) {
            soma += 2.0 * f.applyAsDouble(a + i * h);
        }
        return (h / 2.0) * soma;
    }

    // 4. Regra do Trapézio Repetida (Dados tabelados y[] com passo h fixo)
    public static double trapezioTabelado(double[] y, double h) {
        int n = y.length - 1;
        double soma = y[0] + y[n];
        for (int i = 1; i < n; i++) {
            soma += 2.0 * y[i];
        }
        return (h / 2.0) * soma;
    }

    // 5. Regra do Trapézio com passo variável (ex: curva ROC / AUC)
    public static double trapezioPassoVariavel(double[] x, double[] y) {
        double area = 0.0;
        for (int i = 0; i < x.length - 1; i++) {
            area += ((x[i + 1] - x[i]) * (y[i] + y[i + 1])) / 2.0;
        }
        return area;
    }

    // 6. Regra de Simpson 1/3 Simples
    public static double simpson13Simples(DoubleUnaryOperator f, double a, double b) {
        double h = (b - a) / 2.0;
        return (h / 3.0) * (f.applyAsDouble(a) + 4.0 * f.applyAsDouble(a + h) + f.applyAsDouble(b));
    }

    // 7. Regra de Simpson 1/3 Repetida (Função f - exige n par)
    public static double simpson13Repetida(DoubleUnaryOperator f, double a, double b, int n) {
        if (n % 2 != 0) {
            throw new IllegalArgumentException("Simpson 1/3 exige n par.");
        }
        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            soma += (i % 2 == 1 ? 4.0 : 2.0) * f.applyAsDouble(x);
        }
        return (h / 3.0) * soma;
    }

    // 8. Regra de Simpson 1/3 Repetida (Dados tabelados y[])
    public static double simpson13Tabelado(double[] y, double h) {
        int n = y.length - 1;
        if (n % 2 != 0) {
            throw new IllegalArgumentException("Simpson 1/3 exige n par.");
        }
        double soma = y[0] + y[n];
        for (int i = 1; i < n; i++) {
            soma += (i % 2 == 1 ? 4.0 : 2.0) * y[i];
        }
        return (h / 3.0) * soma;
    }

    // 9. Regra de Simpson 3/8 Simples
    public static double simpson38Simples(DoubleUnaryOperator f, double a, double b) {
        double h = (b - a) / 3.0;
        return (3.0 * h / 8.0) * (f.applyAsDouble(a)
                + 3.0 * f.applyAsDouble(a + h)
                + 3.0 * f.applyAsDouble(a + 2.0 * h)
                + f.applyAsDouble(b));
    }

    // 10. Regra de Simpson 3/8 Repetida (Função f - exige n múltiplo de 3)
    public static double simpson38Repetida(DoubleUnaryOperator f, double a, double b, int n) {
        if (n % 3 != 0) {
            throw new IllegalArgumentException("Simpson 3/8 exige n múltiplo de 3.");
        }
        double h = (b - a) / n;
        double soma = f.applyAsDouble(a) + f.applyAsDouble(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            soma += (i % 3 == 0 ? 2.0 : 3.0) * f.applyAsDouble(x);
        }
        return (3.0 * h / 8.0) * soma;
    }

    // 11. Regra de Simpson 3/8 Repetida (Dados tabelados y[])
    public static double simpson38Tabelado(double[] y, double h) {
        int n = y.length - 1;
        if (n % 3 != 0) {
            throw new IllegalArgumentException("Simpson 3/8 exige n múltiplo de 3.");
        }
        double soma = y[0] + y[n];
        for (int i = 1; i < n; i++) {
            soma += (i % 3 == 0 ? 2.0 : 3.0) * y[i];
        }
        return (3.0 * h / 8.0) * soma;
    }

    // 12. Simpson Combinado (resolve qualquer n >= 2, usando 3/8 nos 3 primeiros se n for ímpar)
    public static double simpsonCombinado(double[] y, double h) {
        int n = y.length - 1;
        if (n < 2) throw new IllegalArgumentException("Exige n >= 2.");
        if (n % 2 == 0) return simpson13Tabelado(y, h);
        if (n == 3) return simpson38Tabelado(y, h);

        // n ímpar >= 5: aplica 3/8 nos índices [0..3] e 1/3 no restante [3..n]
        double parte38 = (3.0 * h / 8.0) * (y[0] + 3.0 * y[1] + 3.0 * y[2] + y[3]);
        double[] resto = new double[n - 3 + 1];
        System.arraycopy(y, 3, resto, 0, resto.length);
        return parte38 + simpson13Tabelado(resto, h);
    }

    public static void main(String[] args) {
        // Exemplo dos slides: integral de e^(-x^2) de 0 a 1 com n = 6 (Exato ≈ 0.746824133)
        DoubleUnaryOperator f = x -> Math.exp(-x * x);
        double a = 0.0, b = 1.0;
        int n = 6;

        System.out.printf("Riemann (Médio):    %.8f%n", somaRiemann(f, a, b, n, 0.5));
        System.out.printf("Trapézio Repetida:  %.8f%n", trapezioRepetida(f, a, b, n));
        System.out.printf("Simpson 1/3 Rep.:   %.8f%n", simpson13Repetida(f, a, b, n));
        System.out.printf("Simpson 3/8 Rep.:   %.8f%n", simpson38Repetida(f, a, b, n));
    }
}