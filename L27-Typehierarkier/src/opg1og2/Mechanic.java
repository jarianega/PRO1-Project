package opg1og2;

public class Mechanic extends Person{
    private int apprenticeshipTestYear;
    private double hourlyWage;

    public Mechanic(String name, String address, int apprenticeshipTestYear, double hourlyWage) {
        super(name, address);
        this.apprenticeshipTestYear = apprenticeshipTestYear;
        this.hourlyWage = hourlyWage;
    }

    public int getApprenticeshipTestYear() {
        return apprenticeshipTestYear;
    }

    public double getHourlyWage() {
        return hourlyWage;
    }

    public double weeklySalary(){
        return hourlyWage * 37;
    }
}
