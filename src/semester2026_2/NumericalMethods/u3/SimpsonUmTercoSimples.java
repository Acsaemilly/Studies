package semester2026_2.NumericalMethods.u3;

import java.util.Locale;

public class SimpsonUmTercoSimples {

    /**
     * Define a função matemática f(x) que será integrada.
     * Altere a expressão de retorno conforme a equação desejada.
     */
    public static double f(double x) {
        // Exemplo: f(x) = x²
        return Math.pow(x, 2);
    }

    /**
     * Calcula e imprime todos os resultados da Regra de Simpson 1/3 Simples.
     *
     * @param a Limite inferior de integração
     * @param b Limite superior de integração
     */
    public static void calcularSimpsonUmTercoSimples(double a, double b) {
        Locale.setDefault(Locale.US);

        // Equivale a: h <- (b - a) / 2
        double h = (b - a) / 2.0;
        double xMedio = a + h;

        // Avalia f(x) nos três pontos da regra
        double fa = f(a);           // Extremo inferior (peso 1)
        double fMedio = f(xMedio);  // Ponto médio (peso 4)
        double fb = f(b);           // Extremo superior (peso 1)

        double somaPonderada = fa + (4.0 * fMedio) + fb;
        double integral = (h / 3.0) * somaPonderada;

        System.out.println("====================================================");
        System.out.printf("Regra de Simpson 1/3 Simples | Intervalo: [%.2f, %.2f]%n", a, b);
        System.out.printf("Passo (h): %.4f%n", h);
        System.out.println("----------------------------------------------------");
        System.out.printf("Extremo inferior | a     = %.4f | f(a)     = %.4f (peso 1)%n", a, fa);
        System.out.printf("Ponto médio      | a + h = %.4f | f(a + h) = %.4f (peso 4 -> %.4f)%n", xMedio, fMedio, 4.0 * fMedio);
        System.out.printf("Extremo superior | b     = %.4f | f(b)     = %.4f (peso 1)%n", b, fb);
        System.out.println("----------------------------------------------------");
        System.out.printf("Soma ponderada: %.4f%n", somaPonderada);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("====================================================\n");
    }
}