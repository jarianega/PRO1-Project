package opg5;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>(List.of(
                new Customer("fornavn", "aefternavn"),
                new Customer("fornavn", "befternavn"),
                new Customer("fornavn", "cefternavn"),
                new Customer("fornavn", "defternavn"),
                new Customer("fornavn", "fefternavn"),
                new Customer("fornavn", "gefternavn"),
                new Customer("fornavn", "hefternavn")
        ));

        Customer customer = new Customer("fornavn", "eefternavn");

        System.out.println(customers);
        indsætKunde(customers, customer);
        System.out.println(customers);
    }

    /**
     * Indsætter kunde i kunder.
     * Pre: kunder er sorteret
     */
    public static void indsætKunde(ArrayList<Customer> kunder, Customer kunde){
        boolean found = false;
        int i = 0;
        while(!found && i < kunder.size()){
            if(kunde.compareTo(kunder.get(i)) < 0){
                kunder.add(i,kunde);
                found = true;
            }
            else{
                i++;
            }
        }
    }
}
