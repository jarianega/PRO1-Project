package ex2;

public class Customer implements Comparable<Customer> {
    private String firstName;
    private String lastName;
    private int age;

    public Customer(String firstName, String lastName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public int compareTo(Customer o) {
        if(lastName.compareTo(o.lastName) == 0){
            if(firstName.compareTo(o.firstName) == 0){
                return Integer.compare(age, o.age); // alternativt return age - o.age;
            }
            return firstName.compareTo(o.firstName);
        }
        return lastName.compareTo(o.lastName);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + age;
    }
}
