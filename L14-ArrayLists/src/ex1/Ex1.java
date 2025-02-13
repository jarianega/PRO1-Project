package ex1;

import java.util.ArrayList;

public class Ex1 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Hans");
        names.add("Viggo");
        names.add("Jens");
        names.add("Bente");
        names.add("Bent");
        System.out.println(names.size());
        names.add(2, "Jane");
        System.out.println(names);
        names.remove(1);
        names.add(0, "Pia");
        names.add(names.size(), "Ib");
        System.out.println(names.size());
        names.remove(2);
        names.add(2, "Hansi");
        System.out.println(names.size());
        System.out.println(names);
        for(int i = 0; i < names.size(); i++){
            String element = names.get(i);
            int length = element.length();
            System.out.print(length + ", ");
        }
        System.out.println();
        for(String element : names){
            System.out.print(element.length() + ", ");
        }
    }
}
