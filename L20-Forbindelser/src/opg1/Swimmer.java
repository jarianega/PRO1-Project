package opg1;

import java.util.ArrayList;

public class Swimmer {
    private String name;
    private ArrayList<Double> lapTimes;
    private TrainingPlan trainingPlan;

    public Swimmer(String name, ArrayList<Double> lapTimes) {
        this.name = name;
        this.lapTimes = lapTimes;
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Double> getLapTimes() {
        return lapTimes;
    }

    public TrainingPlan getTrainingPlan() {
        return trainingPlan;
    }

    /**
     * Pre: Swimmer has no trainingplan
     */
    public void setTrainingPlan(TrainingPlan trainingPlan) {
        this.trainingPlan = trainingPlan;
    }

    public void removeTrainingPlan(){
        this.trainingPlan = null;
    }

    /** Return the fastest lap time. */
    public double bestLapTime() {
        double bestLapTime = Double.MAX_VALUE; //Alternativt første tid: laptimes.get(0)
        for(int i = 0; i < lapTimes.size(); i++){
            Double lapTime = lapTimes.get(i);
            if(lapTime < bestLapTime){
                bestLapTime = lapTime;
            }
        }
        return bestLapTime;
    }

    /**
     * Returns how many training hours the swimmer has each week.
     */
    public int allTrainingHours(){
        return  trainingPlan.getWeeklyStrengthHours() +
                trainingPlan.getWeeklyStrengthHours();
    }
}
