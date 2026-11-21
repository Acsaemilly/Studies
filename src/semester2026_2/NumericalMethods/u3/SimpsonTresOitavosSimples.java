package semester2026_2.NumericalMethods.u3;

import java.util.Locale;

public class SimpsonTresOitavosSimples {

    /**
     * Define a função matemática f(x) que será integrada.
     * Altere a expressão de retorno conforme a equação desejada.
     */
    public static double f(double x) {
        // Exemplo: f(x) = x²
        return Math.pow(x, 2);
    }

    /**
     * Calcula e imprime todos os resultados da Regra de Simpson 3/8 Simples.
     *
     * @param a Limite inferior de integração
     * @param b Limite superior de integração
     */
    public static void calcularSimpsonTresOitavosSimples(double a, double b) {
        Locale.setDefault(Locale.US);

        // Equivale a: h <- (b - a) / 3
        double h = (b - a) / 3.0;
        double x1 = a + h;
        double x2 = a + 2.0 * h;

        // Avalia f(x) nos quatro pontos da regra
        double fa = f(a);     // Extremo inferior (peso 1)
        double fx1 = f(x1);   // Primeiro ponto interno (peso 3)
        double fx2 = f(x2);   // Segundo ponto interno (peso 3)
        double fb = f(b);     // Extremo superior (peso 1)

        double somaPonderada = fa + (3.0 * fx1) + (3.0 * fx2) + fb;
        double integral = (3.0 * h / 8.0) * somaPonderada;

        System.out.println("==========================================================");
        System.out.printf("Regra de Simpson 3/8 Simples | Intervalo: [%.2f, %.2f]%n", a, b);
        System.out.printf("Passo (h): %.4f%n", h);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Extremo inferior | a      = %.4f | f(a)      = %.4f (peso 1)%n", a, fa);
        System.out.printf("Ponto interno 1  | a + h  = %.4f | f(a + h)  = %.4f (peso 3 -> %.4f)%n", x1, fx1, 3.0 * fx1);
        System.out.printf("Ponto interno 2  | a + 2h = %.4f | f(a + 2h) = %.4f (peso 3 -> %.4f)%n", x2, fx2, 3.0 * fx2);
        System.out.printf("Extremo superior | b      = %.4f | f(b)      = %.4f (peso 1)%n", b, fb);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Soma ponderada: %.4f%n", somaPonderada);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("==========================================================\n");
    }
}