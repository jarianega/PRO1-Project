package ex4;

public class PersonTester {
    public static void main(String[] args) {
        Person person1 = new Person("Hans Jensen");
        person1.setAddress("Sønderhøj 30");
        person1.setMonthlySalary(1000);
        System.out.println(person1.getName());
        System.out.println(person1.getAddress());
        System.out.println(person1.getMonthlySalary());
        System.out.println();

        person1.setAddress("Sønderhøj 10");
        person1.setMonthlySalary(2000);
        person1.printPerson();
        System.out.println();
        System.out.println(person1.getYearlySalary());
    }
}
