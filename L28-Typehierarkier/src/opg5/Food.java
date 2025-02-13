package opg5;

public class Food extends Item{
    private int shelfLifeDays;

    public Food(double price, String name, String description, int shelfLifeDays) {
        super(price, name, description);
        this.shelfLifeDays = shelfLifeDays;
    }

    @Override
    public double salesPrice() {
        return getPrice() * 1.05;
    }
}
