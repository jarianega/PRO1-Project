package opg3;

import java.util.ArrayList;

public class Person {
    private String name;
    private int age;
    ArrayList<Gift> giftsGiven = new ArrayList<>();
    ArrayList<Gift> giftsReceived = new ArrayList<>();

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Person{" +
                "age=" + age +
                '}';
    }

    public ArrayList<Gift> getGiftsGiven() {
        return giftsGiven;
    }

    public ArrayList<Gift> getGiftsReceived() {
        return giftsReceived;
    }

    public double getTotalValueGiftsReceived(){
        double totalValue = 0;
        for(Gift gift : giftsReceived){
            totalValue += gift.getPrice();
        }
        return totalValue;
    }

    public ArrayList<Person> getGivers(){
        ArrayList<Person> givers = new ArrayList<>();
        for(Gift gift : giftsReceived){
            givers.add(gift.getGiver());
        }
        return givers;
    }
}
