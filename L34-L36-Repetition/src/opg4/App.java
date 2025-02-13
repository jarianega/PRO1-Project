package opg4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        findfællesTal("Repetition/src/opg4/numbers1.txt", "Repetition/src/opg4/numbers2.txt", "Repetition/src/opg4/numbers3.txt");
    }

    /**
     * Lav en sorteret fil i fileNameNy, der indeholder alle
     * heltal, som de to filer filename1 og filename2 har til fælles. * Pre: filename1 og filename2 er navne på to sorterede filer.
     */
    public static void findfællesTal(String fileName1, String fileName2, String fileNameNy){
        File readFile1 = new File(fileName1);
        File readFile2 = new File(fileName2);
        File writeFile = new File(fileNameNy);

        int maxValue = 2147483647;

        try(Scanner scan1 = new Scanner(readFile1);
            Scanner scan2 = new Scanner(readFile2);
            PrintWriter writer = new PrintWriter(writeFile)){

            int k1 = scan1.nextInt();
            int k2 = scan2.nextInt();
            while(k1 != maxValue || k2 != maxValue){
                if(k1 == k2){
                    writer.println(k1);
                    k1 = scan1.nextInt();
                    k2 = scan2.nextInt();
                }
                else if(k1 < k2){
                    k1 = scan1.nextInt();
                }
                else {
                    k2 = scan2.nextInt();
                }
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
