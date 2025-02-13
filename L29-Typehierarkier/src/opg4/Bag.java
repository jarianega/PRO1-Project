package opg4;

import java.util.ArrayList;

public class Bag {
    private ArrayList<Item> items = new ArrayList<>();

    public void addItem(String itemName){
//        boolean itemExists = false;
//        for(Item item : items){
//            if(item.getName().equals(itemName)){
//                item.setQuantity(item.getQuantity()+1);
//                itemExists = true;
//            }
//        }
//        if(!itemExists){
//            items.add(new Item(itemName));
//        }

        Item item = getItemByName(itemName);

        if(item != null){
            item.setQuantity(item.getQuantity()+1);
        } else{
            items.add(new Item(itemName));
        }
    }

    public int count(String itemName){
//        for(Item item : items){
//            if(item.getName().equals(itemName)){
//                return item.getQuantity();
//            }
//        }

//        if(item != null){
//            return item.getQuantity();
//        }
//        return 0;

        Item item = getItemByName(itemName);
        return item != null ? item.getQuantity() : 0;
    }

    private Item getItemByName(String itemName){
        for(Item item : items){
            if(item.getName().equals(itemName)){
                return item;
            }
        }
        return null;
    }

    private class Item {
        private String name;
        private int quantity;

        public Item(String name){
            this.name = name;
            this.quantity = 1;
        }

        public String getName() {
            return name;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public int getQuantity() {
            return quantity;
        }
    }
}
