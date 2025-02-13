package opg4;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        TrainingPlan trainingPlan = new TrainingPlan('A', 16, 10);

        trainingPlan.createSwimmer("Jan",new ArrayList<>(List.of(1.02, 1.01, 0.99, 0.98, 1.02, 1.04, 0.99)));

        trainingPlan.createSwimmer("Bo", new ArrayList<>(List.of(1.05, 1.01, 1.04, 1.06, 1.08, 1.04, 1.02)));

        for(Swimmer swimmer : trainingPlan.getSwimmers()){
            System.out.println("Navn: " + swimmer.getName() + ", laptimes: " + swimmer.getLapTimes());
        }
    }
}
