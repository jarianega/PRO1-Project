package ex7;

import java.util.Arrays;

public class Ex7Test {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        System.out.println(Arrays.toString(array));
        switchFistAndLastElement(array);
        System.out.println(Arrays.toString(array));
        replaceEvenNumbersWithZero(array);
        System.out.println(Arrays.toString(array));
        System.out.println(getSecondHighestElement(array));
        System.out.println(isSortedAscending(array));
        shiftToRight(array);
        System.out.println(Arrays.toString(array));
        System.out.println(hasDoublets(array));
    }

    public static void switchFistAndLastElement(int[] array) {
        int i = array.length;
        int firstElement = array[0];
        int lastElement = array[i - 1];
        array[0] = lastElement;
        array[i - 1] = firstElement;
    }

    public static void replaceEvenNumbersWithZero(int[] array) {
        for(int i = 0; i < array.length; i++){
            if(array[i]%2==0){
                array[i] = 0;
            }
        }
    }

    public static int getSecondHighestElement(int[] array) {
        int highestElement = 0;
        int secondHighestElement = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] > highestElement){
                highestElement = array [i];
            }
            if(array[i] > secondHighestElement && array [i] < highestElement){
                secondHighestElement = array [i];
            }
        }
        return secondHighestElement;
    }

    public static boolean isSortedAscending(int[] array) {
        boolean isSortedAscending = true;
        for(int i = 0; i < array.length-1; i++){
            for(int j = i+1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    isSortedAscending = false;
                }
            }
        }
        return isSortedAscending;
    }

    public static void shiftToRight(int[] array) {
        int length = array.length;
        int firstElement = array[0];
        int lastElement = array[length - 1];
        for(int i = length-1; i > 0; i --){
            array[i] = array[i-1];
        }
        array[0] = lastElement;
    }

    public static boolean hasDoublets(int[] array) {
        boolean hasDouble = false;
        for(int i = 0; i < array.length; i++){
            for(int j = i+1; j < array.length; j++){
                if(array[i] == array[j]){
                    hasDouble = true;
                }
            }
        }
        return hasDouble;
    }
}
