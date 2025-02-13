package ex4;

public class Person {
    // name
    private final String name;
    //address
    private String address;
    //monthly salary
    private int monthlySalary;

    //constructor person
    public Person(String name) {
        this.name = name;
    }

    //return name of person
    public String getName(){
        return name;
    }

    //set address (mutator method)
    public void setAddress(String address){
        this.address = address;
    }
    //get address (accessor method)
    public String getAddress(){
        return address;
    }

    //set monthly salary
    public void setMonthlySalary(int monthlySalary){
        this.monthlySalary = monthlySalary;
    }
    //get monthly salary
    public int getMonthlySalary(){
        return monthlySalary;
    }

    //print person's name, address, and monthly salary
    public void printPerson(){
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Monthly salary: " + monthlySalary);
    }

    //calculate yearly salary
    public double getYearlySalary(){
        return (monthlySalary*12)*1.025;
    }
}
