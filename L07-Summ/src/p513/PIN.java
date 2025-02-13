package p513;

import java.util.Scanner;

public class PIN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pin1 = scanner.nextInt();

        if(pin1==1234){
            System.out.println("Your PIN is correct");
        }
        else{
            System.out.println("Your PIN is incorrect");
            System.out.println("Try again");
            int pin2 = scanner.nextInt();
            if(pin2==1234){
                System.out.println("Your PIN is correct");
            }
            else{
                System.out.println("Your PIN is incorrect");
                System.out.println("Try again");
                int pin3 = scanner.nextInt();
                if(pin3==1234){
                    System.out.println("Your PIN is correct");
                }
                else{
                    System.out.println("Your bank card is blocked");
                }
            }
        }
    }
}
