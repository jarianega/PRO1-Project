package ex3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ex3 {
    public static void insertionSort(String[] array) {
        for (int i = 1; i < array.length; i++) {
            String temp = array[i];
            int j = i;
            while (j > 0 && temp.compareTo(array[j-1]) < 0) {
                array[j] = array[j-1];
                j--;
            }
            array[j] = temp;
        }
    }

    public static void insertionSortCustomer(ArrayList<Customer> customers) {
        for (int i = 1; i < customers.size(); i++) {
            Customer temp = customers.get(i);
            int j = i;
            while (j > 0 && temp.compareTo(customers.get(j-1)) < 0) {
                customers.set(j,customers.get(j-1));
                j--;
            }
            customers.set(j,temp);
        }
    }

    public static void main(String[] args) {
        String[] array = {"Word", "Number", "String", "Integer", "Boolean"};
        System.out.println(Arrays.toString(array));

        insertionSort(array);
        System.out.println(Arrays.toString(array));

        ArrayList<Customer> customers = new ArrayList<>(List.of(
                new Customer("Fornavn","Efternavn", 10),
                new Customer("Fornavn4","Efternavn4", 40),
                new Customer("Fornavn","Efternavn", 20),
                new Customer("Fornavn","Efternavn3", 30)
        ));
        System.out.println(customers);

        insertionSortCustomer(customers);
        System.out.println(customers);
    }
}
