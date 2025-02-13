package ex3.e117;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        File file = new File("L32-Filer og Exceptions/src/ex3/e117/numbers.txt");

        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                String k = scanner.nextLine();
                if(!k.isBlank()){
                    String[] arrayK = k.split(" ");
                    double sum = 0;
                    for(String string : arrayK){
                        sum += Double.parseDouble(string);
                    }
                    System.out.println(sum / arrayK.length);
                }
                else {
                    System.out.println("0");
                }
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
