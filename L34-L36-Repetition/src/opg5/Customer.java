package opg5;

public class Customer implements Comparable<Customer> {
    private String firstName;
    private String lastName;

    public Customer(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public int compareTo(Customer o) {
        if(lastName.compareTo(o.lastName) == 0){
            return firstName.compareTo(o.firstName);
        }
        return lastName.compareTo(o.lastName);
    }

    @Override
    public String toString() {
        return lastName + ", " + firstName;
    }
}
