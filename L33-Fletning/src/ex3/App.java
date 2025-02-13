package ex3;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Customer c1 = new Customer("fornavn1", "efternavn1");
        Customer c2 = new Customer("fornavn2", "efternavn1");
        Customer c3 = new Customer("fornavn3", "efternavn1");
        Customer c4 = new Customer("fornavn4", "efternavn4");
        Customer c5 = new Customer("fornavn5", "efternavn5");
        Customer c6 = new Customer("fornavn6", "efternavn6");
        Customer c7 = new Customer("fornavn7", "efternavn7");
        ArrayList<Customer> customers = new ArrayList<>(List.of(c1, c2, c3, c4, c5, c6, c7));
        Customer[] slowPayers = {c3, c5, c7};

        System.out.println(goodCustomers(customers, slowPayers));
    }

    /**
     * Return a sorted ArrayList containing all customers
     * from l1 that are not in l2.
     * Pre: l1 and l2 are sorted and l2 has no empty
     * entries.
     */
    public static ArrayList<Customer> goodCustomers(ArrayList<Customer> l1, Customer[] l2){
        ArrayList<Customer> goodCustomers = new ArrayList<>();

        int i1 = 0;
        int i2 = 0;
        while (i1 < l1.size() && i2 < l2.length) {
            if (l1.get(i1).compareTo(l2[i2]) == 0) {
                i1++;
                i2++;
            } else if (l1.get(i1).compareTo(l2[i2]) < 0) {
                goodCustomers.add(l1.get(i1));
                i1++;
            } else {
                goodCustomers.add(l2[i2]);
                i2++;
            }
        }

        while (i1 < l1.size()) {
            goodCustomers.add(l1.get(i1));
            i1++;
        }

        return goodCustomers;
    }
}
