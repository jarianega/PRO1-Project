package ex5;

import ex2.Customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ex5 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.addAll(List.of("Word", "Number", "String", "Integer", "Boolean"));
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);

        ArrayList<Customer> customers = new ArrayList<>();
        customers.addAll(List.of(
                new Customer("Fornavn","Efternavn", 10),
                new Customer("Fornavn4","Efternavn4", 40),
                new Customer("Fornavn","Efternavn", 20),
                new Customer("Fornavn","Efternavn3", 30)
        ));
        System.out.println(customers);
        Collections.sort(customers);
        System.out.println(customers);
    }
}
