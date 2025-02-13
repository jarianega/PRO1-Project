package craps;

import java.util.Scanner;

public class CrapsGame {
    Scanner scan = new Scanner(System.in);
    DiceThrower thrower = new DiceThrower();
    int win = 0;
    int lose = 0;


    /**
     * Simulates playing one game of craps.
     */
    public void play() {
        // TODO
        printRules();
        System.out.println("press enter to start");
        scan.nextLine();
        thrower.roll();

        System.out.println(thrower.rollDescription() + " sum " + thrower.sum());

        if (thrower.sum() == 7 || thrower.sum() == 11) {
            printGameWon();
        } else if (thrower.sum() == 2 || thrower.sum() == 3 || thrower.sum() == 12) {
            printGameLost();
        } else {
            int point = thrower.sum();
            scan.nextLine();
            thrower.roll();
            System.out.println(thrower.rollDescription() + " sum " + thrower.sum());


            while (thrower.sum() != point && thrower.sum() != 7) {
                scan.nextLine();
                thrower.roll();

                System.out.println(thrower.rollDescription() + " sum " + thrower.sum());
            }
            if (thrower.sum() == point) {
                printGameWon();
            } else if (thrower.sum() == 7) {
                printGameLost();
            }
        }
    }


    /**
     * Prints a 'You have won' message.
     */
    public void printGameWon() {
        // TODO
        win++;
        System.out.println("Congratulations, you won! do you want to play again? (Y/n)");
        String answer = scan.nextLine();
        if (answer.equalsIgnoreCase("n")) {
            printStats();
            scan.close();
        } else {
            play();
        }

    }

    /**
     * Prints a 'You have lost' message.
     */
    public void printGameLost() {
        // TODO
        lose++;
        System.out.println("Too bad, you lost! do you want to play again? (Y/n)");
        String answer = scan.nextLine();
        if (answer.equalsIgnoreCase("n")) {
            printStats();
            scan.close();
        } else {
            play();
        }
    }

    /**
     * Prints the rules of craps.
     */
    public void printRules() {
        // TODO
        System.out.println("_____________________________________________________________");
        System.out.println("Rules of CRAPS:");
        System.out.println("Roll the dice. If the sum of the dice is 7 or 11, you win.");
        System.out.println("If the sum of the dice is 2, 3 or 12, you lose.");
        System.out.println("If the sum is something else, roll the dice again.");
        System.out.println("You now have to roll the same sum as the first one to win.");
        System.out.println("If you roll 7 you lose.");
        System.out.println("_____________________________________________________________");
    }

    public void printStats() {
        System.out.println("number of wins: " + win);
        System.out.println("number of loses: " + lose);
    }

}
