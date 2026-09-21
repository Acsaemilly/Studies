package semester2026_2.DataStructures1.JavaExercises;

import java.util.*;

public class Exercises<E> {
    public List<E> invert(List<E> lista){
        List<E> invertido = new ArrayList<>();
        for (int i = lista.size() ; i >=0 ; i--){
            invertido.add(lista.get(i));
        }
        return invertido;
    }

    public void exibir(E[] vetor){
        for (int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }

    public HashSet<E> semRepeticao(E[] vetor){
        HashSet<E> semRep = new HashSet<>();
        for (int i = 0 ; i < vetor.length ; i++){
            semRep.add(vetor[i]);
        }
        return semRep;
    }

    public ArrayList<E> primeiroUltimo(ArrayList<E> vetor){
        ArrayList<E> auxiliar = new ArrayList<>();
        auxiliar.add(vetor.getFirst());
        auxiliar.add(vetor.getLast());
        return auxiliar;
    }

    public HashMap<E, Integer> alfabeto(E[] vetor){
        HashMap<E, Integer> mapa = new HashMap<>();
        for (int i = 0; i < vetor.length ; i++){
           if (mapa.containsKey(vetor[i])){
               mapa.put(vetor[i], mapa.get(vetor[i]) + 1);
           } else {
               mapa.put(vetor[i], 1);
            }
        }
        return mapa;

    }

    public void contarChar(String frase){
        HashMap<Character, Integer> caract = new HashMap<>();
        frase = frase.trim();
        for(int i = 0; i < frase.length() ; i++){
            if (caract.containsKey(frase.charAt(i))){
                caract.put(frase.charAt(i), caract.get(frase.charAt(i))+1);
            } else {
                caract.put(frase.charAt(i), 1);
            }
        }
        System.out.println(caract);
    }

    public int somaRepet(int num1, int num2) {
        int result = 0;

        while (num1 >= num2) {
            result += num1;
            num1--;
        }

        return result;
    }

    public int somaRecur(int num1, int num2) {
        if (num1 == num2) {
            return num1;
        }

        return num1 + somaRecur(num1 - 1, num2);
    }

    public int fibonnaci(int posicao){
        if (posicao ==0){
            return 0;
        }
        if (posicao==1){
            return 1;
        }
        return fibonnaci(posicao -1) + fibonnaci(posicao -2);
    }

    public int fatorial(int num){
        if(num == 1 ){
            return 1;
        }
        return num * fatorial(num-1);
    }

    public int somaUmN(int num){
        if(num==1){
            return 1;
        }
        return num+(somaUmN(num-1));
    }

    public int power(int base, int expoente){
        if(expoente == 1){
            return base;
        }
        return base * (power(base, expoente-1));
    }
}
