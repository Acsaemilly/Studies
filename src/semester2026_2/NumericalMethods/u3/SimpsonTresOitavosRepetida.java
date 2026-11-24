package semester2026_2.NumericalMethods.u3;
import java.util.Locale;

public class SimpsonTresOitavosRepetida {

    /**
     * Define a função matemática f(x) que será integrada.
     * Altere a expressão de retorno conforme a equação desejada.
     */
    public static double f(double x) {
        // Exemplo: f(x) = x²
        return Math.pow(x, 2);
    }

    /**
     * Calcula e imprime todos os resultados da Regra de Simpson 3/8 Repetida.
     *
     * @param a Limite inferior de integração
     * @param b Limite superior de integração
     * @param n Número de subintervalos (deve ser um inteiro positivo e múltiplo de 3)
     */
    public static void calcularSimpsonTresOitavosRepetida(double a, double b, int n) {
        Locale.setDefault(Locale.US);

        // Valida se n é positivo e múltiplo de 3
        if (n <= 0 || n % 3 != 0) {
            System.out.println("Erro: n deve ser um número inteiro positivo e múltiplo de 3!");
            return;
        }

        double h = (b - a) / n;

        // Extremos têm peso 1
        double fa = f(a);
        double fb = f(b);
        double soma = fa + fb;

        System.out.println("==========================================================");
        System.out.printf("Regra de Simpson 3/8 Repetida | Intervalo: [%.2f, %.2f] | n = %d%n", a, b, n);
        System.out.printf("Largura de cada subintervalo (h): %.4f%n", h);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Extremo inferior (i = 0) | x = %.4f | f(a) = %.4f (peso 1)%n", a, fa);
        System.out.printf("Extremo superior (i = %d) | x = %.4f | f(b) = %.4f (peso 1)%n", n, b, fb);
        System.out.println("----------------------------------------------------------");

        // Peso 2 nas junções entre blocos (i % 3 == 0) e peso 3 nos demais pontos internos
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            double fx = f(x);
            int peso;
            double termo;

            if (i % 3 == 0) {
                peso = 2;
                termo = 2.0 * fx;
            } else {
                peso = 3;
                termo = 3.0 * fx;
            }

            soma += termo;

            System.out.printf("i = %d | x = %.4f | f(x) = %.4f | peso %d -> %.4f%n", i, x, fx, peso, termo);
        }

        double integral = (3.0 * h / 8.0) * soma;

        System.out.println("----------------------------------------------------------");
        System.out.printf("Soma ponderada total: %.4f%n", soma);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("==========================================================\n");
    }
}