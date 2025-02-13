package ex3;

public class Test {
    public static void main(String[] args) {
        Player player1 = new Player("Hans", 30);
        Player player2 = new Player("Viggo", 45);
        Player player3 = new Player("Jens", 25);
        Player player4 = new Player("Bente", 15);
        Team team = new Team("Hold1");

        player1.setScore(30);
        player1.addScore(35);
        player2.setScore(65);
        player3.setScore(20);
        player4.setScore(50);

        team.addPlayer(player1);
        team.addPlayer(player2);
        team.addPlayer(player3);
        team.addPlayer(player4);
        team.printPlayers();
        System.out.println(team.calcAverageAge());
        System.out.println(team.calcTotalScore());
        System.out.println(team.calcOldPlayersScore(27));
        System.out.println(team.maxScore());
        System.out.println(team.bestPlayerNames());
    }
}
