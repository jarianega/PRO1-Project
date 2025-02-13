package p51;

import java.util.Scanner;

public class DateApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int month = scanner.nextInt();
        int day = scanner.nextInt();
        Date date = new Date(month, day);

        System.out.println(date.getSeason());
    }
}
