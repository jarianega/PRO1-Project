package opg5;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Item> items = new ArrayList<>();
        Cart shopping = new Cart(items);

        Item food = new Food(100, "fødevare", "beskrivelse", 10);
        Item electricity = new Electronics(200, "elartikel", "beskrivelse", 30);
        Item liquour = new Liquour(300, "spiritus", "beskrivelse", 40);

        shopping.addItem(food);
        shopping.addItem(electricity);
        shopping.addItem(liquour);

        System.out.println(shopping.receipt());
    }
}
