package opg1og2;

public class Survoyer extends Mechanic{
    private int weeklyInspections;

    public Survoyer(String name, String address, int apprenticeshipTestYear, double hourlyWage, int weeklyInspections) {
        super(name, address, apprenticeshipTestYear, hourlyWage);
        this.weeklyInspections = weeklyInspections;
    }

    public int getWeeklyInspections() {
        return weeklyInspections;
    }

    @Override
    public double weeklySalary() {
        int paySupplement = weeklyInspections * 29;
        return super.weeklySalary() + paySupplement;
    }
}
