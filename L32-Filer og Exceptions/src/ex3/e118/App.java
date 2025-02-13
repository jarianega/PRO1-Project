package ex3.e118;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner keyboardScanner = new Scanner(System.in);
        String filename = "L32-Filer og Exceptions/src/ex3/e118/";

        System.out.println("File name: ");
        filename += keyboardScanner.nextLine();
        File file = new File(filename);

        try(Scanner scanner = new Scanner(file)){
            int characters = 0;
            int words = 0;
            int lines = 0;

            while(scanner.hasNextLine()){
                lines++;
                String k = scanner.nextLine();
                String[] arrayK = k.split(" ");
                words += arrayK.length;
                for(String string : arrayK){
                    characters += string.length();
                }
            }

            System.out.println("Number of characters: " + characters);
            System.out.println("Number of words: " + words);
            System.out.println("Number of lines: " + lines);
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
