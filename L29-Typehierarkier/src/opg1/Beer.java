package opg1;

public class Beer implements Measurable {
    private String name;
    private double alcoholPercent;

    public Beer(String name, double alcoholPercent){
        this.name = name;
        this.alcoholPercent = alcoholPercent;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getMeasure() {
        return alcoholPercent;
    }
}
