package opg3;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        Person person1 = new Person("navn1", 10);
        Person person2 = new Person("navn2", 20);
        Person person3 = new Person("navn3", 30);
        Person person4 = new Person("navn4", 40);

        Gift gift1 = new Gift("beskrivelse1",10.0, person1);
        Gift gift2 = new Gift("beskrivelse2",20.0, person1);
        Gift gift3 = new Gift("beskrivelse3",30.0, person2);
        Gift gift4 = new Gift("beskrivelse4",40.0, person3);
        Gift gift5 = new Gift("beskrivelse5",50.0,person4);

        gift1.setReceiver(person2);
        gift2.setReceiver(person3);
        gift3.setReceiver(person4);
        gift4.setReceiver(person1);
        gift5.setReceiver(person1);

        ArrayList<Person> persons = new ArrayList<>();
        persons.addAll(List.of(person1, person2, person3, person4));
        for(Person person : persons){
            System.out.println("Total value of " + person.getName() + "'s received gifts: " + person.getTotalValueGiftsReceived());
            System.out.print("The persons that " + person.getName() + " receives gifts from: ");
            for(Person giver : person.getGivers()){
                System.out.print(giver.getName() + ", ");
            }
            System.out.println();
            System.out.print("Gifts " + person.getName() + " has received: ");
            for(Gift gift : person.getGiftsReceived()){
                System.out.print(gift.getDescription() + ", ");
            }
            System.out.println();
            System.out.println();
        }
    }
}
