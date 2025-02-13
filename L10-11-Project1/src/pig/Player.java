package pig;

public class Player {
    private String name;
    private int totalPoint;
    private int roundPoint;

    public int getRoundPoint() {
        return roundPoint;
    }

    public void updateRoundPoint(int roundPoint) {
        this.roundPoint = this.roundPoint + roundPoint;
    }

    public void deleteRoundPoints(){
        roundPoint = 0;
    }

    public Player(String name) {
        this.name = name;

    }

    public void opdateTotal(){
        totalPoint = totalPoint + roundPoint;

    }

    public int getTotalPoint(){
        return totalPoint;
    }


    public String getName(){
        return name;
    }




}
