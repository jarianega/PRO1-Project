package ex2;

public class Employee {
    // The name of the employee.
    private final String firstname;
    private final String lastname;
    // Whether the employee is a trainee or not.
    private boolean trainee;
    // The age of the employee.
    private int age;

    /**
     * Create an employee as a trainee with the given name and age.
     */
    public Employee(String firstname, String lastname, int age) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.trainee = true;
        this.age = age;
    }

    /**
     * Return the full name of the employee.
     */
    public String getName() {
        return firstname + " " + lastname;
    }

    /**
     * Return the firstname of the employee.
     */
    public String getFirstname(){
        return firstname;
    }

    /**
     * Return the lastname of the employee.
     */
    public String getLastname() {
        return lastname;
    }

    /**
     * Return the trainee state of the employee.
     */
    public boolean isTrainee() {
        return trainee;
    }

    /**
     * Set the trainee state of the employee.
     */
    public void setTrainee(boolean trainee) {
        this.trainee = trainee;
    }

    /**
     * Return a description of the employee (for test purposes).
     */
    @Override
    public String toString() {
        return firstname + " " + lastname + " (trainee: " + trainee + ")";
    }

    /**
     * Print a description of the employee.
     */
    public void printEmployee() {
        System.out.println("*******************");
        System.out.println("Firsname: " + firstname);
        System.out.println("Lastname: " + lastname);
        System.out.println("Trainee: " + trainee);
        System.out.println("Age: " + age);
        System.out.println("*******************");
    }

    /**
     * Return the age of the employee.
     */
    public int getAge() {
        return age;
    }

    /**
     * Set the age of the employee
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Birthday of the employee adds 1 to employee's age
    */
    public void birthday() {
        age = age+1;
    }
}
