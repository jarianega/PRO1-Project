package opg2;

public class Test {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Fornavn","Efternavn", 10);
        Customer customer2 = new Customer("Fornavn","Efternavn", 20);
        Customer customer3 = new Customer("Fornavn","Efternavn3", 30);
        Customer customer4 = new Customer("Fornavn4","Efternavn4", 40);
        Customer[] customers = {customer1, customer2, customer3, customer4};

        Customer biggestCustomer = biggestCustomer(customers);
        System.out.println("Biggest customer:\nFirstname: " + biggestCustomer.getFirstName() + "\nLastname: " + biggestCustomer.getLastName() + "\nAge: " + biggestCustomer.getAge());

        Customer[] biggerThanCustomer = biggerThanCustomer(customers,customer2);
        System.out.println("\nCustomers bigger than customer 2:");
        for (Customer customer : biggerThanCustomer) {
            System.out.println("Firstname: " + customer.getFirstName() + "\nLastname: " + customer.getLastName() + "\nAge: " + customer.getAge());
        }
    }

    public static Customer biggestCustomer(Customer[] customers){
        Customer biggestCustomer = customers[0];
        for(int i = 1; i < customers.length; i++){
            if(customers[i].compareTo(customers[i-1]) > 0){
                biggestCustomer = customers[i];
            }
        }
        return biggestCustomer;
    }

    public static Customer[] biggerThanCustomer(Customer[] customers, Customer customer){
        int amountOfCustomersBiggerThanCustomer = 0;
        for (Customer c : customers) {
            if (c.compareTo(customer) > 0) {
                amountOfCustomersBiggerThanCustomer++;
            }
        }
        Customer[] biggerThanCustomer = new Customer[amountOfCustomersBiggerThanCustomer]; // alternativt bare = new Customer[customers.length];
        int j = 0; // kan være i, hvis for-loopet er et for each
        for(int i = 0; i < customers.length; i++){
            if (customers[i].compareTo(customer) > 0) {
                biggerThanCustomer[j] = customers[i];
                j++;
            }
        }
        return biggerThanCustomer;
    }
}