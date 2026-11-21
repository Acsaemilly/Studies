package semester2026_2.NumericalMethods.u3;

import java.util.Locale;

public class IntegracaoTabulada {

    /**
     * Regra dos Trapézios Repetida para pontos tabelados (y, h).
     * Equivale a: h/2 * (y[0] + 2*sum(y[1:n]) + y[n])
     *
     * @param y Vetor com os valores ordenados y_0, y_1, ..., y_n
     * @param h Espaçamento constante entre os pontos
     */
    public static void trapezios(double[] y, double h) {
        Locale.setDefault(Locale.US);

        if (y == null || y.length < 2) {
            throw new IllegalArgumentException("Trapézios: o vetor y deve ter pelo menos 2 pontos.");
        }

        // Número de subintervalos: n = len(y) - 1
        int n = y.length - 1;

        // Extremos têm peso 1: y[0] + y[n]
        double soma = y[0] + y[n];

        System.out.println("==========================================================");
        System.out.printf("Regra dos Trapézios (Dados Tabelados) | n = %d | h = %.4f%n", n, h);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Extremo inicial (i = 0)  | y[0]  = %.4f (peso 1)%n", y[0]);
        System.out.printf("Extremo final   (i = %d)  | y[%d]  = %.4f (peso 1)%n", n, n, y[n]);
        System.out.println("----------------------------------------------------------");

        // Pontos internos (fatia y[1:n] do Python) têm peso 2
        for (int i = 1; i < n; i++) {
            double termo = 2.0 * y[i];
            soma += termo;
            System.out.printf("i = %d | y[%d] = %.4f | peso 2 -> %.4f%n", i, i, y[i], termo);
        }

        double integral = (h / 2.0) * soma;

        System.out.println("----------------------------------------------------------");
        System.out.printf("Soma ponderada: %.4f%n", soma);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("==========================================================\n");
    }

    /**
     * Regra de 1/3 de Simpson Repetida para pontos tabelados (y, h).
     * Equivale a: h/3 * (y[0] + 4*sum(y[1:n:2]) + 2*sum(y[2:n:2]) + y[n])
     *
     * @param y Vetor com os valores ordenados y_0, y_1, ..., y_n
     * @param h Espaçamento constante entre os pontos
     */
    public static void simpson13(double[] y, double h) {
        Locale.setDefault(Locale.US);

        if (y == null || y.length < 3) {
            throw new IllegalArgumentException("1/3 de Simpson: o vetor y deve ter pelo menos 3 pontos.");
        }

        // Número de subintervalos: n = len(y) - 1
        int n = y.length - 1;

        // Validação equivalente ao raise ValueError do Python
        if (n % 2 != 0) {
            throw new IllegalArgumentException("1/3 de Simpson: n deve ser par (n atual = " + n + ")");
        }

        // Extremos têm peso 1: y[0] + y[n]
        double soma = y[0] + y[n];

        System.out.println("==========================================================");
        System.out.printf("Regra de Simpson 1/3 (Dados Tabelados) | n = %d | h = %.4f%n", n, h);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Extremo inicial (i = 0)  | y[0]  = %.4f (peso 1)%n", y[0]);
        System.out.printf("Extremo final   (i = %d)  | y[%d]  = %.4f (peso 1)%n", n, n, y[n]);
        System.out.println("----------------------------------------------------------");

        // Índices ímpares (y[1:n:2]) recebem peso 4; índices pares internos (y[2:n:2]) recebem peso 2
        for (int i = 1; i < n; i++) {
            int peso = (i % 2 == 1) ? 4 : 2;
            double termo = peso * y[i];
            soma += termo;

            System.out.printf("i = %d | y[%d] = %.4f | peso %d -> %.4f%n", i, i, y[i], peso, termo);
        }

        double integral = (h / 3.0) * soma;

        System.out.println("----------------------------------------------------------");
        System.out.printf("Soma ponderada: %.4f%n", soma);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("==========================================================\n");
    }

    /**
     * Regra de 3/8 de Simpson Repetida para pontos tabelados (y, h).
     * Equivale a: 3*h/8 * s
     *
     * @param y Vetor com os valores ordenados y_0, y_1, ..., y_n
     * @param h Espaçamento constante entre os pontos
     */
    public static void simpson38(double[] y, double h) {
        Locale.setDefault(Locale.US);

        if (y == null || y.length < 4) {
            throw new IllegalArgumentException("3/8 de Simpson: o vetor y deve ter pelo menos 4 pontos.");
        }

        // Número de subintervalos: n = len(y) - 1
        int n = y.length - 1;

        // Validação equivalente ao raise ValueError do Python
        if (n % 3 != 0) {
            throw new IllegalArgumentException("3/8 de Simpson: n deve ser múltiplo de 3 (n atual = " + n + ")");
        }

        // Extremos têm peso 1: s = y[0] + y[n]
        double s = y[0] + y[n];

        System.out.println("==========================================================");
        System.out.printf("Regra de Simpson 3/8 (Dados Tabelados) | n = %d | h = %.4f%n", n, h);
        System.out.println("----------------------------------------------------------");
        System.out.printf("Extremo inicial (i = 0)  | y[0]  = %.4f (peso 1)%n", y[0]);
        System.out.printf("Extremo final   (i = %d)  | y[%d]  = %.4f (peso 1)%n", n, n, y[n]);
        System.out.println("----------------------------------------------------------");

        // Múltiplos de 3 internos recebem peso 2; demais pontos internos recebem peso 3
        for (int i = 1; i < n; i++) {
            int peso = (i % 3 == 0) ? 2 : 3;
            double termo = peso * y[i];
            s += termo;

            System.out.printf("i = %d | y[%d] = %.4f | peso %d -> %.4f%n", i, i, y[i], peso, termo);
        }

        double integral = (3.0 * h / 8.0) * s;

        System.out.println("----------------------------------------------------------");
        System.out.printf("Soma ponderada: %.4f%n", s);
        System.out.printf("Integral aproximada: %.4f%n", integral);
        System.out.println("==========================================================\n");
    }
}
