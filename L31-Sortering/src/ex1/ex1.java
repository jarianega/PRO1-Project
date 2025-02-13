package ex1;

import java.util.ArrayList;
import java.util.List;

public class ex1 {
    public static void bubbleSort(ArrayList<String> arrayList){
        for (int i = arrayList.size()-1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (arrayList.get(j).compareTo(arrayList.get(j+1)) > 0) {
                    String temp = arrayList.get(j);
                    arrayList.set(j,arrayList.get(j+1));
                    arrayList.set(j+1, temp);
                }
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>(List.of(
                "Word",
                "Number",
                "String",
                "Integer",
                "Boolean"
        ));
        System.out.println(arrayList);

        bubbleSort(arrayList);
        System.out.println(arrayList);
    }
}
