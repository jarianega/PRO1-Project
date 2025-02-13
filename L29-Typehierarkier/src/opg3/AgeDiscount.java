package opg3;

public class AgeDiscount implements Discount{
    private final int customerAge;

    public AgeDiscount(int customerAge){
        this.customerAge = customerAge;
    }

    public double getDiscount(double price) {
        return price * (customerAge / 100.0);
    }
}
