package opg5;

import java.util.ArrayList;

public class Cart {
    private ArrayList<Item> items;

    public Cart(ArrayList<Item> items){
        this.items = items;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public double totalPrice(){
        double totalPrice = 0;
        for(Item item : items){
            totalPrice += item.salesPrice();
        }
        return totalPrice;
    }


    public String receipt(){
        StringBuilder receipt = new StringBuilder();
        for(Item item : items){
            receipt.append(item).append("\n");
        }
        receipt.append(String.format("%-14s: %8.2f kr", "I alt", totalPrice()));

        return receipt.toString();
    }
}
