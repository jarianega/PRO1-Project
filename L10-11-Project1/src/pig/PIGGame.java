package pig;

import java.util.Scanner;

public class PIGGame {
    Scanner scan = new Scanner(System.in);
    Die die = new Die();
    Player player1 = new Player("Jens");
    Player player2 = new Player("Hanne");

    public void play() {
        boolean finished = false;
        boolean player1turn = true;
        Player x;
        while (!finished) {
            if (player1turn) {
                x = player1;
            } else {
                x = player2;
            }
            System.out.println(x.getName() + " turn");
            die.roll();
            System.out.println(die.getFaceValue());

            if (die.getFaceValue() == 1) {
                x.deleteRoundPoints();
                System.out.println("round point: " + x.getRoundPoint());
            } else {
                x.updateRoundPoint(die.getFaceValue());
                System.out.println("round point: " + x.getRoundPoint());
                System.out.println("Roll again? (Y/n) ");
            }
            String answer = scan.nextLine();
            if (answer.equalsIgnoreCase("n") || die.getFaceValue() == 1) {
                x.opdateTotal();
                System.out.println("total point: " + x.getTotalPoint());
                player1turn = !player1turn;
            }
            if (x.getTotalPoint() >= 100) {
                System.out.println(x.getName() + " won");
                finished = true;
            }

        }

    }

    public void setPlayer1(Player player1) {
        this.player1 = player1;
    }

    public void setPlayer2(Player player2) {
        this.player2 = player2;
    }

}
