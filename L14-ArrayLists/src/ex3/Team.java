package ex3;

import java.util.ArrayList;

public class Team {
    private String name;
    private ArrayList<Player> players;

    public Team(String name){
        this.name = name;
        this.players = new ArrayList<Player>();
    }

    public String getName(){
        return name;
    }

    public ArrayList<Player> getPlayers(){
        return players;
    }

    public void addPlayer(Player p){
        players.add(p);
    }

    public void printPlayers(){
        int nr = 1;
        for(Player p : players){
            System.out.println("Player" + nr++ + ": " + "navn: " + p.getName() + ", alder: " + p.getAge() + ", score: " + p.getScore());
        }
    }

    public double calcAverageAge(){
        double sum = 0;
        for(Player p : players){
            sum += p.getAge();
        }
        double average = sum / players.size();
        return average;
    }

    public int calcTotalScore(){
        int total = 0;
        for(Player p : players){
            total += p.getScore();
        }
        return total;
    }

    public int calcOldPlayersScore(int ageLimit){
        int total = 0;
        for(Player p : players){
            if(p.getAge() >= ageLimit){
                total += p.getScore();
            }
        }
        return total;
    }

    public int maxScore(){
        int maxScore = 0;
        for(Player p : players){
            if(p.getScore() > maxScore){
                maxScore = p.getScore();
            }
        }
        return maxScore;
    }

    public ArrayList<String> bestPlayerNames(){
        int maxScore = 0; // alternativt sætte maxScore = metoden maxScore() og undgå al kode indtil arraylisten!
        for(Player p : players){
            if(p.getScore() > maxScore){
                maxScore = p.getScore();
            }
        }
        ArrayList<String> bestPlayerNames = new ArrayList<>();
        for(Player p : players) {
            if (p.getScore() == maxScore) {
                bestPlayerNames.add(p.getName());
            }
        }
        return bestPlayerNames;
    }
}
