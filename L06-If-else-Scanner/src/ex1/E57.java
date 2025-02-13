package ex1;

import java.util.Scanner;

public class E57 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x1 = scan.nextInt();
        int x2 = scan.nextInt();
        int x3 = scan.nextInt();

        if(x1<x2 && x2<x3){
                System.out.println("increasing");
        }
        else if(x1>x2 && x2>x3){
                System.out.println("decreasing");
        }
        else{
            System.out.println("neither");
        }
    }
}
