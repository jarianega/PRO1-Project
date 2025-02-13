import java.util.Scanner;

public class Ex3App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int x = a;
        int sum = 0;
        while (x <= b) {
            if(x%2!=0){
                sum = sum + x;
            }
            x = x +1;
        }
        System.out.println(sum);
    }
}
