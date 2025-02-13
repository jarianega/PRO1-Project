package ex1;

import java.util.Scanner;

public class E51 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        if (x<0){
            System.out.println("x is neagtive");
        }
        else if (x==0){
            System.out.println("x is zero");
        }
        else if(x>0){
            System.out.println("x is positive");
        }
    }
}
