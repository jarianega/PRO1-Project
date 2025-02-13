package opg5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileUtil {
    public int max(String filename) {
        int max = 0;

        File file = new File(filename);

        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextInt()) {
                int next = scan.nextInt();
                if(next > max){
                    max = next;
                }
            }
        } catch (FileNotFoundException exception) {
            System.out.println(exception);
        }

        return max;
    }

    public int min(String filename) {
        int min = Integer.MAX_VALUE;

        File file = new File(filename);

        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextInt()) {
                int next = scan.nextInt();
                if(next < min){
                    min = next;
                }
            }
        } catch (FileNotFoundException exception) {
            System.out.println(exception);
        }

        return min;
    }

    public double gennemsnit(String filename) {
        double gennemsnit;
        double sum = 0;
        int count = 0;

        File file = new File(filename);

        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextInt()) {
                int next = scan.nextInt();
                sum += next;
                count ++;
            }
        } catch (FileNotFoundException exception) {
            System.out.println(exception);
        }

        gennemsnit = sum / count;
        return gennemsnit;
    }
}
