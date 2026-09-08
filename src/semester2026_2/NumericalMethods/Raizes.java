package semester2026_2.NumericalMethods;

public class Raizes {

    // Contadores separados para cada método
    private int contadorNewton = 1;
    private int contadorSecante = 1;
    private int contadorBisseccao = 1;
    private int contadorFalsaP = 1;

    // Função dada para Newton, troca somente aqui (não mexa nas derivadas abaixo)
    public double funcao(double x) {
        return (Math.pow(2.71828, -x) -x);
    }

    public double derivadaForward(double x) {
        double h = 0.000001; // número pequeno usado pra calcular a derivada
        return (funcao(x + h) - funcao(x)) / h;
    }

    public double derivadaBackward(double x) {
        double h = 0.000001; // número pequeno usado pra calcular a derivada
        return (funcao(x) - funcao(x - h)) / h;
    }

    public double derivadaCentral(double x) {
        double h = 0.000001; // número pequeno usado pra calcular a derivada
        return (funcao(x + h) - funcao(x - h)) / (2 * h);
    }

    //-------------------------------------------------------------------------
    // NEWTON-RAPHSON
    // Usa derivadas pra calcular a reta tangente
    // único ponto inicial, convergência quadrática (alta) e melhor usado quando já se tem uma boa estimativa da posição da raiz

    public double newtonRaphson(double x, int iterac) {

        double fx = funcao(x); // MUDE A FUNCAO

        // Verifica se a entrada já é uma raiz
        if (Math.abs(fx) < 0.000001) {
            System.out.println("A entrada já é uma raiz: " + x);
            return x;
        }

        // Verifica se atingiu o limite de interações
        if (iterac <= 0) {
            System.out.println("Limite de interações atingido.");
            System.out.println("Não foi encontrada uma raiz.");
            return x;
        }

        double flx = derivadaCentral(x);

        // Evita divisão por zero
        if (Math.abs(flx) < 0.000001) {
            System.out.println("Não é possível continuar: derivada igual a zero.");
            return x;
        }

        double nextx = x - (fx / flx);

        System.out.printf("%-10s %-15s %-15s %-15s%n",
                "Iteração", "xn", "f(xn)", "f'(xn)");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-10d %-15.6f %-15.6f %-15.6f%n",
                contadorNewton, x, fx, flx);

        contadorNewton++;

        // Verifica se o próximo valor já é uma raiz
        if (Math.abs(funcao(nextx)) < 0.000001) {
            System.out.println("Raiz encontrada: " + nextx);
            return nextx;
        }

        iterac--;

        return newtonRaphson(nextx, iterac);
    }


    //-------------------------------------------------------------------------
    // MÉTODO DA SECANTE
    // Utiliza o cálculo da secante para achar a raíz. Dois pontos inicias, convergÊncia superlinear
    // + lento e + robusto que o de Newton

    public double secante(double x0, double x1, int interac) {

        double fx0 = funcao(x0); // NÃO ESQUECA DE MUDAR A FUNCAO
        double fx1 = funcao(x1);

        // Verifica se alguma das entradas já é uma raiz
        if (Math.abs(fx0) < 0.000001) {
            System.out.println("x0 já é uma raiz: " + x0);
            return x0;
        }

        if (Math.abs(fx1) < 0.000001) {
            System.out.println("x1 já é uma raiz: " + x1);
            return x1;
        }

        // Verifica limite de interações
        if (interac <= 0) {
            System.out.println("Limite de interações atingido.");
            System.out.println("Não foi encontrada uma raiz.");
            return x1;
        }

        // Evita divisão por zero
        if (Math.abs(fx1 - fx0) < 0.000001) {
            System.out.println("Não é possível continuar: divisão por zero.");
            return x1;
        }

        double x2 = x1 - ((fx1 * (x1 - x0)) / (fx1 - fx0)); // fórmula (não mexa)

        System.out.printf("%-10s %-15s %-15s %-15s%n",
                "Iteração", "x0", "x1", "x2");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-10d %-15.6f %-15.6f %-15.6f%n",
                contadorSecante, x0, x1, x2);

        contadorSecante++;

        // Verifica se x2 já é raiz
        if (Math.abs(funcao(x2)) < 0.000001) {
            System.out.println("Raiz encontrada: " + x2);
            return x2;
        }

        interac--;

        return secante(x1, x2, interac);
    }


    //-------------------------------------------------------------------------
    // MÉTODO DA BISSECÇÃO
    // Segue bolzano, utiliza ponto médio para se aproximar da raiz, divide intervalo pela metade
    // lento, precisa de muitas transições

    public double bisseccao(double a, double b, int iterac) {

        double fxa = Math.exp(-a) - a;
        double fxb = Math.exp(-b) - b;

        // Verifica se alguma das entradas já é uma raiz
        if (Math.abs(fxa) < 0.000001) {
            System.out.println("a já é uma raiz: " + a);
            return a;
        }

        if (Math.abs(fxb) < 0.000001) {
            System.out.println("b já é uma raiz: " + b);
            return b;
        }

        // Verifica limite de interações
        if (iterac <= 0) {
            System.out.println("Limite de interações atingido.");
            System.out.println("Não foi encontrada uma raiz.");
            return (a + b) / 2;
        }

        // Verifica se existe uma raiz no intervalo
        if (fxa * fxb > 0) {
            System.out.println("Não existe garantia de raiz no intervalo.");
            return (a + b) / 2;
        }

        double xm = (a + b) / 2;
        double fxm = Math.exp(-xm) - xm;

        System.out.printf("%-10s %-15s %-15s %-15s%n",
                "Iteração", "a", "b", "xm");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-10d %-15.6f %-15.6f %-15.6f%n",
                contadorBisseccao, a, b, xm);

        contadorBisseccao++;

        System.out.println("f(xm) = " + fxm);

        // Verifica se o ponto médio já é raiz
        if (Math.abs(fxm) < 0.000001) {
            System.out.println("Raiz encontrada: " + xm);
            return xm;
        }

        iterac--;

        // Escolhe o novo intervalo
        if (fxm * fxa < 0) {
            return bisseccao(a, xm, iterac);
        } else {
            return bisseccao(xm, b, iterac);
        }
    }


    //-------------------------------------------------------------------------
    // MÉTODO DA FALSA POSIÇÃO
    // Bolzano, melhor se for uma reta
    // pode grudar numa extremidade, + rápido que a bissecção

    public double falsaP(double a, double b, int iterac) {

        double fa = Math.exp(-a) - a; // MUDAR AQUI
        double fb = Math.exp(-b) - b; // MUDAR AQUI

        // Verifica se alguma das entradas já é uma raiz
        if (Math.abs(fa) < 0.000001) {
            System.out.println("a já é uma raiz: " + a);
            return a;
        }

        if (Math.abs(fb) < 0.000001) {
            System.out.println("b já é uma raiz: " + b);
            return b;
        }

        // Verifica limite de interações
        if (iterac <= 0) {
            System.out.println("Limite de interações atingido.");
            System.out.println("Não foi encontrada uma raiz.");
            return (a + b) / 2;
        }

        // Verifica se existe uma raiz no intervalo
        if (fa * fb > 0) {
            System.out.println("Não existe garantia de raiz no intervalo.");
            return (a + b) / 2;
        }

        // Evita divisão por zero
        if (Math.abs(fb - fa) < 0.000001) {
            System.out.println("Não é possível continuar: divisão por zero.");
            return (a + b) / 2;
        }

        double x = b - (((fb * (b - a)) / (fb - fa)));
        double fx = Math.exp(-x) - x; // MUDAR AQUI

        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
                "Iteração", "a", "b", "x", "f(x)");
        System.out.println("--------------------------------------------------------------------");
        System.out.printf("%-10d %-15.6f %-15.6f %-15.6f %-15.6f%n",
                contadorFalsaP, a, b, x, fx);

        contadorFalsaP++;

        // Verifica se x já é raiz
        if (Math.abs(fx) < 0.000001) {
            System.out.println("Raiz encontrada: " + x);
            return x;
        }

        iterac--;

        // Escolhe o novo intervalo
        if (fx * fa < 0) {
            return falsaP(a, x, iterac);
        } else {
            return falsaP(x, b, iterac);
        }
    }
}
