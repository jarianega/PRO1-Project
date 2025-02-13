package opg2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArrayList<Integer> fileNumbers = new ArrayList<>();

        File file = new File("L32-Filer og Exceptions/src/opg2/fil.txt");
        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextInt()){
                fileNumbers.add(scanner.nextInt());
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }

        for(int i = fileNumbers.size()-1; i >= 0; i--){
            System.out.println(fileNumbers.get(i));
        }
    }
}
