package e516;

import java.util.Scanner;

public class CardApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String cardNotation = scanner.next();
        Card card = new Card(cardNotation);
        System.out.println(card.getDescription());
    }
}
