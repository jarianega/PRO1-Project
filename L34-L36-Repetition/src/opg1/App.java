package opg1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        String fileName = "Repetition/src/opg1/talfil.txt";
        System.out.println(linFileSearch(fileName,4203));
        System.out.println(linFileSearch(fileName, 42030));
    }

    public static boolean linFileSearch(String fileName, int target) {
        File file = new File(fileName);
        boolean found = false;
        try (Scanner scan = new Scanner(file)) {
            while (!found && scan.hasNext()) {
                int k = Integer.parseInt(scan.nextLine());
                if (k == target) {
                    found = true;
                }
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
        return found;
    }
}
