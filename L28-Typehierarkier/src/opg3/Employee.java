package opg3;

public abstract class Employee {
    private String name;
    private String address;
    private double hourlyWage;

    public Employee(String name, String address, double hourlyWage){
        this.name = name;
        this.address = address;
        this.hourlyWage = hourlyWage;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public double weeklySalary(){
        return hourlyWage * 37;
    }
}
