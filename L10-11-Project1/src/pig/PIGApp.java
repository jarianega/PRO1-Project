package pig;

public class PIGApp {
    public static void main(String[] args) {
        PIGGame game = new PIGGame();
        Player player1 = new Player("Jens");
        game.setPlayer1(player1);
        Player player2 = new Player("Hans");
        game.setPlayer2(player2);
        game.play();

    }
}
