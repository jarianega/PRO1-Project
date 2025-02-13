package ex3.e114;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner keyboardScanner = new Scanner(System.in);
        String inpputFileName = "L32-Filer og Exceptions/src/ex3/e114/";
        String outputFileName = "L32-Filer og Exceptions/src/ex3/e114/";

        System.out.println("Input file name: ");
        inpputFileName += keyboardScanner.nextLine();
        File input = new File(inpputFileName);

        System.out.println("Output file name: ");
        outputFileName += keyboardScanner.nextLine();;
        File output = new File(outputFileName);

        try(Scanner scanner = new Scanner(input); PrintWriter writer = new PrintWriter(output)){
            int lineNumber = 1;
            while (scanner.hasNextLine()){
                String k = scanner.nextLine();
                writer.println("/* " + lineNumber + " */ " + k);
                lineNumber++;
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
