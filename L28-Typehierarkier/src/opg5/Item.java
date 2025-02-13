package opg5;

public class Item {
    private double price;
    private String name;
    private String description;

    public Item(double price, String name, String description){
        this.price = price;
        this.name = name;
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public double salesPrice(){
        return price * 1.25;
    }

    @Override
    public String toString() {
        return String.format("%-14s: %8.2f kr", name, salesPrice());
    }
}
