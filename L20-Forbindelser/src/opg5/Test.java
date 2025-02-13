package opg5;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Series series = new Series("Friends",new ArrayList<>(List.of("Monica","Phoebe", "Ross", "Rachel")));
        series.createEpisode(1, new ArrayList<>(List.of("Joe")), 50);
        series.createEpisode(2, new ArrayList<>(List.of("Chandler")), 55);

        System.out.println(series.totalLength());
        System.out.println(series.getGuestActors());
    }
}
