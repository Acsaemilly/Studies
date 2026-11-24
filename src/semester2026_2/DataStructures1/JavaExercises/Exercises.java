package semester2026_2.DataStructures1.JavaExercises;

public class Exercises {

    public void reverter (char[] frase){
        char[] fraseInvertida = new char[frase.length];
        int cont = 0;
        for (int i = frase.length - 1 ; i >= 0; i--){
            fraseInvertida[cont] = frase[i];
            cont++;
        }
    }

    public int maiorElemento(int[] vetor){
        int maior = vetor[0];
        for (int i = 1; i < vetor.length;i++){
            if(maior<vetor[i]){
                maior = vetor[i];
            }
        }
        return maior;
    }
}
