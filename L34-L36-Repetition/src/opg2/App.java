package opg2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        String fileName = "Repetition/src/opg2/personer.txt";
        System.out.println(linFileSearchPerson(fileName, "Andersen"));
        System.out.println(linFileSearchPerson(fileName, "Hansen"));
        System.out.println(linFileSearchPerson(fileName, "Pedersen"));
    }

    public static String linFileSearchPerson(String fileName, String target) {
        File file = new File(fileName);
        String personName = "";

        try (Scanner scan = new Scanner(file)) {
            while (personName.equals("") && scan.hasNext()) {
                String k = scan.nextLine();
                String subk = k.substring(k.lastIndexOf(' ') + 1);
                if (subk.equals(target)) {
                    personName = k.substring(k.indexOf(' '));
                }
            }
        } catch (FileNotFoundException exception) {
            System.out.println(personName);
        }
        return personName;
    }
}