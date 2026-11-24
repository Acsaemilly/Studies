package semester2026_2.NumericalMethods.u3;
import java.util.Locale;

public class TrapezioRepetida {

    /**
     * Define a função matemática f(x) que será integrada.
     * Altere a expressão de retorno conforme a equação desejada.
     */
    public static double f(double x) {
        // Exemplo: f(x) = x²
        return Math.pow(x, 2);
    }

    /**
     * Calcula e imprime todos os resultados da Regra do Trapézio Repetida.
     *
     * @param a Limite inferior de integração
     * @param b Limite superior de integração
     * @param n Número de subintervalos (trapézios)
     */
    public static void calcularTrapezioRepetida(double a, double b, int n) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: O número de subintervalos (n) deve ser maior que zero.");
            return;
        }

        // Equivale a: h <- (b - a) / n
        double h = (b - a) / n;

        // Extremos têm peso 1
        double fa = f(a);
        double fb = f(b);
        double soma = fa + fb;

        System.out.println("====================================================");
        System.out.printf("Regra do Trapézio Repetida | Intervalo: [%.2f, %.2f] | n = %d%n", a, b, n);
        System.out.printf("Largura de cada subintervalo (h): %.4f%n", h);
        System.out.println("----------------------------------------------------");
        System.out.printf("Extremo inferior (i = 0) | x = %.4f | f(a) = %.4f (peso 1)%n", a, fa);
        System.out.printf("Extremo superior (i = %d) | x = %.4f | f(b) = %.4f (peso 1)%n", n, b, fb);
        System.out.println("----------------------------------------------------");

        // Pontos internos têm peso 2
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            double fx = f(x);
            double termo = 2.0 * fx;

            soma += termo;

            System.out.printf("i = %d | x = %.4f | f(x) = %.4f | 2 * f(x) = %.4f%n", i, x, fx, termo);
        }

        // Equivale a: integral <- (h / 2) * soma
        double integral = (h / 2.0) * soma;

        System.out.println("----------------------------------------------------");
        System.out.printf("Soma ponderada total: %.4f%n", soma);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("====================================================\n");
    }
}