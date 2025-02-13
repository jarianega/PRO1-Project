package opg3;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static double totalWeeklySalary(ArrayList<Employee> list){
        double totalWeeklySalary = 0;

        for(Employee employee : list){
            totalWeeklySalary += employee.weeklySalary();
        }

        return totalWeeklySalary;
    }

    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>(List.of(
                new Mechanic("navn1","adresse1", 150, 2021),
                new Mechanic("navn2","adresse2", 150, 2022),
                new Mechanic("navn3","adresse3", 150, 2023),
                new Foreman("navn4", "adresse4", 150, 2024,  200),
                new Foreman("navn5", "adresse5", 150, 2025,  200),
                new Survoyer("navn6", "adresse6", 150, 2026, 15),
                new WorkingBoy("navn7", "adresse7",130),
                new WorkingBoy("navn8", "adresse8",130)));

        System.out.println(totalWeeklySalary(list));
    }
}