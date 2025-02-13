package opg5;

public class Electronics extends Item{
    private double averageHourlyEnergyConsumption;

    public Electronics(double price, String name, String description, double averageHourlyEnergyConsumption) {
        super(price, name, description);
        this.averageHourlyEnergyConsumption = averageHourlyEnergyConsumption;
    }

    @Override
    public double salesPrice() {
        return getPrice() * 0.30 < 3 ? getPrice() + 3 : getPrice() * 1.30;
    }
}
