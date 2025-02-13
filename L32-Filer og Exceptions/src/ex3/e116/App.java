package ex3.e116;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner keyboardScanner = new Scanner(System.in);
        String filename = "L32-Filer og Exceptions/src/ex3/e116/";

        System.out.println("File name: ");
        filename += keyboardScanner.nextLine();
        File file = new File(filename);

        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                String k = scanner.nextLine();
                String[] arrayK = k.split(" ");
                double k0 = Double.parseDouble(arrayK[0]);
                double k1 = Double.parseDouble(arrayK[1]);
                double total = k0 + k1;
                System.out.println(total / 2.0);
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
