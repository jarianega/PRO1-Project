package ex1;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ArrayList<Customer> customers1 = new ArrayList<>(List.of(
                new Customer("fornavn", "aefternavn"),
                new Customer("fornavn", "cefternavn"),
                new Customer("fornavn", "eefternavn"),
                new Customer("fornavn", "gefternavn")
        ));

        ArrayList<Customer> customers2 = new ArrayList<>(List.of(
                new Customer("fornavn", "befternavn"),
                new Customer("fornavn", "defternavn"),
                new Customer("fornavn", "fefternavn"),
                new Customer("fornavn", "hefternavn")
        ));

        System.out.println(mergeAllCustomers(customers1, customers2));
    }

    /**
     * Return a sorted list containing all customers
     * from the lists l1 and l2.
     * Pre: l1 and l2 are sorted.
     */
    public static ArrayList<Customer> mergeAllCustomers (ArrayList<Customer> l1, ArrayList<Customer> l2) {
        ArrayList<Customer> merged = new ArrayList<>();

        int i1 = 0;
        int i2 = 0;
        while (i1 < l1.size() && i2 < l2.size()) {
            if (l1.get(i1).compareTo(l2.get(i2)) < 0) {
                merged.add(l1.get(i1));
                i1++;
            } else {
                merged.add(l2.get(i2));
                i2++;
            }
        }

        while (i1 < l1.size()) {
            merged.add(l1.get(i1));
            i1++;
        }
        while (i2 < l2.size()) {
            merged.add(l2.get(i2));
            i2++;
        }

        return merged;
    }
}
