package opg5;

public class Liquour extends Item{
    private double alcoholPercent;
    private static final int taxLimit = 90; // undgå magiske konstanter!
    private static final double minTax = 1.80; // static fordi variablen derfor kun gemmes ét sted i hukommelsen frem for i alle objekter
    private static final double maxTax = 2.20;

    public Liquour(double price, String name, String description, double alcoholPercent) {
        super(price, name, description);
        this.alcoholPercent = alcoholPercent;
    }

    @Override
    public double salesPrice() {
        return getPrice() > taxLimit ? getPrice() * maxTax : getPrice() * minTax;
    }
}
