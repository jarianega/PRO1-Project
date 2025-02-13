package opg2;

import java.util.ArrayList;

public class TrainingPlan {
    private char level;
    private int weeklyWaterHours;
    private int weeklyStrengthHours;
    private ArrayList<Swimmer> swimmers = new ArrayList<>();

    public TrainingPlan(char level, int weeklyWaterHours, int weeklyStrengthHours) {
        this.level = level;
        this.weeklyWaterHours = weeklyWaterHours;
        this.weeklyStrengthHours = weeklyStrengthHours;
    }

    public char getLevel() {
        return level;
    }

    public int getWeeklyStrengthHours() {
        return weeklyStrengthHours;
    }

    public int getWeeklyWaterHours() {
        return weeklyWaterHours;
    }

    public int allTrainingHours(){
        return weeklyStrengthHours + weeklyWaterHours;
    }

    public ArrayList<Swimmer> getSwimmers() {
        return swimmers;
    }

    public void addSwimmer(Swimmer swimmer){
        swimmers.add(swimmer);
    }

    public void addSwimmer(String jan, ArrayList<Double> lapTimes) {
    }
}
