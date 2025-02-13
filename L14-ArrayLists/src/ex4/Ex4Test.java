package ex4;

import java.util.ArrayList;

public class Ex4Test {
    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<>();
        array.add(10);
        array.add(15);
        array.add(20);
        array.add(25);
        System.out.println(array);
        System.out.println(isSortedAscending(array));
        switchFirstAndLast(array);
        System.out.println(array);
        replaceEvenNumbersWithZero(array);
        System.out.println(array);
        System.out.println(getSecondHighest(array));
        System.out.println(isSortedAscending(array));
        System.out.println(shiftToRight(array));
        System.out.println(hasDoublets(array));
    }

    public static void switchFirstAndLast(ArrayList<Integer> list){
        int size = list.size()-1;
        int first = list.get(0);
        int last = list.get(size);
        list.set(0, last);
        list.set(size,first);
    }

    public static void replaceEvenNumbersWithZero(ArrayList<Integer> list){
        for(int i = 0; i < list.size(); i++){
            if(list.get(i)%2==0){
                list.set(i,0);
            }
        }
    }

    public static int getSecondHighest(ArrayList<Integer> list){
        int highest = 0;
        int secondHighest = 0;
        for(int i = 0; i < list.size(); i++){
            if(list.get(i) > highest){
                highest = list.get(i);
            }
            if(list.get(i) > secondHighest && list.get(i) < highest){
                secondHighest = list.get(i);
            }
        }
        return secondHighest;
    }

    public static boolean isSortedAscending(ArrayList<Integer> list){
        boolean isSortedAscending = true;
        for(int i = 0; i < list.size(); i++){
            for(int j = i+1; j < list.size(); j++){
                if(list.get(i) > list.get(j)){
                    isSortedAscending = false;
                }
            }
        }
        return isSortedAscending;
    }

    public static ArrayList<Integer> shiftToRight(ArrayList<Integer> list){
        ArrayList<Integer> newList = new ArrayList<>();
        int size = list.size()-1;
        int first = list.get(0);
        int last = list.get(size);

        for(int i = size; i <= 0; i++){
            newList.set(i, list.get(i-1));
        }
        list.set(0, last);
        list.set(size,first);

        return list;
    }
    // elementerne rykker automatisk, når det er en arraylist, altså kan man nøjes med at gemme last og sætte det ind på 0!

    public static boolean hasDoublets(ArrayList<Integer> list){
        boolean hasDoublets = false;
        for(int i = 0; i < list.size(); i++){
            for(int j = i+1; j < list.size(); j++) {
                if (list.get(i) == list.get(j)) {
                    hasDoublets = true;
                }
            }
        }
        return hasDoublets;
    }
}
