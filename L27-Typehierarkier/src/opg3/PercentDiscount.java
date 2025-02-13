package opg3;

public class PercentDiscount extends Discount {
    private int discountPercentage;

    public PercentDiscount(int discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double getDiscount(double price) {
        double discount = price * (discountPercentage/100.0);
        return discount;
    }
}
