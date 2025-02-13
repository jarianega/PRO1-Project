package ex4ex6;

import java.util.ArrayList;
import java.util.Random;

public class ex4 {
    public static void bubbleSort(ArrayList<Integer> numbers){
        for (int i = numbers.size()-1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (numbers.get(j) > numbers.get(j)+1) {
                    int temp = numbers.get(j);
                    numbers.set(j,numbers.get(j+1));
                    numbers.set(j,temp);
                }
            }
        }
    }

    public static void selectionSort(ArrayList<Integer> numbers){
        for (int i = 0; i < numbers.size() - 1; i++) {
            int indexOfMin = i;
            for (int j = i + 1; j < numbers.size(); j++) {
                if (numbers.get(j) < numbers.get(indexOfMin)) {
                    indexOfMin = j;
                } }
            if (indexOfMin != i) {
                int temp = numbers.get(i);
                numbers.set(i,indexOfMin);
                numbers.set(indexOfMin,temp);
            }
        }
    }

    public static void insertionSort(ArrayList<Integer> numbers){
        for (int i = 1; i < numbers.size(); i++) {
            int temp = numbers.get(i);
            int j = i;
            while (j > 0 && temp < numbers.get(j-1)) {
                numbers.set(j,numbers.get(j-1));
                j--;
            }
            numbers.set(j,temp);
        }
    }

    public static void main(String[] args) {
        Random r = new Random();
        int[] ints = r.ints(1000, 1, 10000).toArray();
        ArrayList<Integer> numbers1 = new ArrayList<>(); for (int e : ints) {
            numbers1.add(e);
        }
        ArrayList<Integer> numbers2 = new ArrayList<>(numbers1);
        ArrayList<Integer> numbers3 = new ArrayList<>(numbers1);
        ArrayList<Integer> numbers4 = new ArrayList<>(numbers1);

        System.out.println("Bubble sort:");
        System.out.println(System.currentTimeMillis());
        bubbleSort(numbers1);
        System.out.println(System.currentTimeMillis());
        System.out.println();

        System.out.println("Selection sort:");
        System.out.println(System.currentTimeMillis());
        selectionSort(numbers2);
        System.out.println(System.currentTimeMillis());
        System.out.println();

        System.out.println("Insertion sort:");
        System.out.println(System.currentTimeMillis());
        insertionSort(numbers3);
        System.out.println(System.currentTimeMillis());
        System.out.println();

        System.out.println("Collections.sort:");
        System.out.println(System.currentTimeMillis());
        insertionSort(numbers4);
        System.out.println(System.currentTimeMillis());
        System.out.println();
    }
}
