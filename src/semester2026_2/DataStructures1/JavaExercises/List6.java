package semester2026_2.DataStructures1.JavaExercises;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class List6 {

    public void decod(String phrase){
        phrase.replace('Z', 'P');
        phrase.replace('E', 'O');
        phrase.replace('N', 'L');
        phrase.replace('I', 'A');
        phrase.replace('T', 'R');
    }

}
