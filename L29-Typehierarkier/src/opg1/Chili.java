package opg1;

public class Chili implements Measurable {
    private String name;
    private int scoville; // ml. 1 og 2000000

    public Chili(String name, int scoville){
        this.name = name;
        this.scoville = scoville;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getMeasure() {
        return scoville;
    }
}
