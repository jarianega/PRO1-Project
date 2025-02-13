package ex2;

public class EmployeeApp {

    public static void main(String[] args) {
        Employee e1 = new Employee("Hans", "Jensen", 50);
        System.out.println("Name: " + e1.getName());
        System.out.println("Trainee? " + e1.isTrainee());
        System.out.println("Age: " + e1.getAge());
        System.out.println();

        e1.setTrainee(false);
        e1.setAge(55);
        e1.birthday();
        e1.printEmployee();
        System.out.println();

        e1.birthday();
        System.out.println(e1.getAge());
    }
}
