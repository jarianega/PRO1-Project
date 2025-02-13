package opg3;

public class Mechanic extends Employee {
    private int apprenticeshipTestYear;

    public Mechanic(String name, String address, double hourlyWage, int apprenticeshipTestYear) {
        super(name, address, hourlyWage);
        this.apprenticeshipTestYear = apprenticeshipTestYear;
    }

    public int getApprenticeshipTestYear() {
        return apprenticeshipTestYear;
    }
}
