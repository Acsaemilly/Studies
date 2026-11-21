package semester2026_2.NumericalMethods.u3;

import java.util.Locale;

public class SomaRiemann {

    /**
     * Define a função matemática f(x) que será integrada.
     * Altere a expressão de retorno conforme a equação desejada.
     */
    public static double f(double x) {
        // Exemplo: f(x) = x²
        return Math.pow(x, 2);
    }

    /**
     * Calcula e imprime todos os resultados da Soma de Riemann.
     *
     * @param a Limite inferior de integração
     * @param b Limite superior de integração
     * @param n Número de subdivisões (retângulos)
     * @param t Posição do ponto amostral (0 = esquerda, 0.5 = médio, 1 = direita)
     */
    public static void calcularSomaRiemann(double a, double b, int n, double t) {
        Locale.setDefault(Locale.US);

        if (n <= 0) {
            System.out.println("Erro: O número de subdivisões (n) deve ser maior que zero.");
            return;
        }

        // Identifica o método escolhido para exibição informativa
        String metodo;
        if (t == 0.0) {
            metodo = "Esquerda (t = 0)";
        } else if (t == 0.5) {
            metodo = "Ponto Médio (t = 0.5)";
        } else if (t == 1.0) {
            metodo = "Direita (t = 1)";
        } else {
            metodo = "Personalizado (t = " + t + ")";
        }

        // Equivale a: h <- (b - a) / n
        double h = (b - a) / n;
        double soma = 0.0;

        System.out.println("==========================================");
        System.out.printf("Soma de Riemann | Intervalo: [%.2f, %.2f] | n = %d%n", a, b, n);
        System.out.println("Método: " + metodo);
        System.out.printf("Largura de cada subintervalo (h): %.4f%n", h);
        System.out.println("------------------------------------------");

        // Equivale a: para i de 0 ate n - 1 faca
        for (int i = 0; i < n; i++) {
            double x = a + (i + t) * h;
            double fx = f(x);
            soma += fx;

            System.out.printf("i = %d | x = %.4f | f(x) = %.4f%n", i, x, fx);
        }

        double integralAproximada = h * soma;

        System.out.println("------------------------------------------");
        System.out.printf("Soma das alturas f(x): %.4f%n", soma);
        System.out.printf("Integral aproximada: %.4f%n", integralAproximada);
        System.out.println("==========================================\n");
    }
}