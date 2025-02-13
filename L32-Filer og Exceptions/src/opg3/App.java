package opg3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class App {
    public static void main(String[] args) {
        File file = new File("L32-Filer og Exceptions/src/opg3/positiveUligeTalUnder100.txt");
        try (PrintWriter writer = new PrintWriter(file)){
            int i = 0;
            while(i <= 100){
                if(i % 2 == 1){
                    writer.println(i);
                }
                i++;
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
