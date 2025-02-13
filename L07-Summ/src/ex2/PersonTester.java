package ex2;

public class PersonTester {

    public static void main(String[] args) {
        // Ex. 2
        Person p1 = new Person("Ib", 2000, 10, 6);
        p1.printPerson();

        int age = p1.calcAge(1991, 2, 27);
        System.out.println(age);

        System.out.println(p1.leapYear(2020));
    }
}
