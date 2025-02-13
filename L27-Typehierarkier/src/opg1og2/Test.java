package opg1og2;

import java.util.ArrayList;
import java.util.List;

public class Test {
    /** Return the total weekly salary for the mechanics. **/
    public static double totalWeeklySalary(ArrayList<Mechanic> list){
        double totalWeeklySalary = 0;

        for(Mechanic mechanic : list){
            totalWeeklySalary += mechanic.weeklySalary();
        }

        return totalWeeklySalary;
    }

    public static void main(String[] args) {
        Mechanic m1 = new Mechanic("navn1","adresse1", 2021, 150);
        Mechanic m2 = new Mechanic("navn2","adresse2", 2022, 150);
        Mechanic m3 = new Mechanic("navn3","adresse3", 2023, 150);
        Mechanic f1 = new Foreman("navn4", "adresse4", 2024, 150, 2021, 200);
        Mechanic f2 = new Foreman("navn5", "adresse5", 2025, 150, 2022, 200);
        Mechanic s1 = new Survoyer("navn6", "adresse6", 2026, 150, 15);

        ArrayList<Mechanic> list = new ArrayList<>();
        list.addAll(List.of(m1,m2,m3,f1,f2,s1));

        System.out.println(totalWeeklySalary(list));
    }
}
