package opg4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        File file = new File("L32-Filer og Exceptions/src/opg4/writer.txt");
        Scanner scanner = new Scanner(System.in);

        try(PrintWriter writer = new PrintWriter(file)){
            int next = 0;
            while(next != -1){
                next = Integer.parseInt(scanner.nextLine());
                if(next % 2 == 0){
                    writer.println(next);
                }
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
