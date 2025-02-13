package ex2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ex2 {
    public static void selectionSort(String[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int indexOfMin = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j].compareTo(array[indexOfMin]) < 0) {
                    indexOfMin = j;
                } }
            if (indexOfMin != i) {
                String temp = array[i];
                array[i] = array[indexOfMin];
                array[indexOfMin] = temp;
            }
        }
    }

    public static void selectionSortCustomer(ArrayList<Customer> customers) {
        for (int i = 0; i < customers.size() - 1; i++) {
            int indexOfMin = i;
            for (int j = i + 1; j < customers.size(); j++) {
                if (customers.get(j).compareTo(customers.get(indexOfMin)) < 0) {
                    indexOfMin = j;
                } }
            if (indexOfMin != i) {
                Customer temp = customers.get(i);
                customers.set(i,customers.get(indexOfMin));
                customers.set(indexOfMin,temp);
            }
        }
    }

    public static void main(String[] args) {
        String[] array = {"Word", "Number", "String", "Integer", "Boolean"};
        System.out.println(Arrays.toString(array));

        selectionSort(array);
        System.out.println(Arrays.toString(array));

        ArrayList<Customer> customers = new ArrayList<>(List.of(
                new Customer("Fornavn","Efternavn", 10),
                new Customer("Fornavn4","Efternavn4", 40),
                new Customer("Fornavn","Efternavn", 20),
                new Customer("Fornavn","Efternavn3", 30)
        ));
        System.out.println(customers);

        selectionSortCustomer(customers);
        System.out.println(customers);
    }
}
