import java.util.Scanner;

public class Ex4App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();

        int sum = 0;
        int length = input.length();
        int i = 0;
        while (i<length) {
            char substring = input.charAt(i);
            int ss = Character.getNumericValue(substring);
            if(ss%2!=0){
                sum = sum + ss;
            }
            i = i + 1;
        }
        System.out.println(sum);
    }
}
