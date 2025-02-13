package opg1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        File file = new File("L32-Filer og Exceptions/src/opg1/fil.txt");
        try (Scanner scanner = new Scanner(file)){
            while(scanner.hasNext()){
                System.out.println(scanner.nextInt() * 2);
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
