import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void contarFrequenciaCaracteres(String texto) {
        // Usamos um HashMap para armazenar o caractere e sua contagem
        Map<Character, Integer> frequencia = new HashMap<>();

        // Percorre cada caractere da String
        for (int i = 0; i < texto.length(); i++) {
            char caractereAtual = texto.charAt(i);

            // Verifica se o caractere já está no mapa
            if (frequencia.containsKey(caractereAtual)) {
                // Se já existe, pega o valor atual e soma 1
                int contagemAtual = frequencia.get(caractereAtual);
                frequencia.put(caractereAtual, contagemAtual + 1);
            } else {
                // Se não existe, adiciona com contagem inicial 1
                frequencia.put(caractereAtual, 1);
            }
        }

        // Exibe o resultado na tela
        // O HashMap não repete chaves, então cada caractere aparecerá apenas uma vez
        for (Map.Entry<Character, Integer> entrada : frequencia.entrySet()) {
            System.out.println(entrada.getKey() + "=" + entrada.getValue());
        }
    }

    public static void main(String[] args) {
    String a = "boa noite";
    contarFrequenciaCaracteres(a);
    }
}
