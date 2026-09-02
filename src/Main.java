import java.io.FileWriter;

public class Main {

    public static void main(String[] args){
        try {
            FileWriter fw = new FileWriter("text.txt");
            fw.write("AI WONT OVERPOWER REAL BAD CODERS");
            fw.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e.getMessage());
        }

    }
}
