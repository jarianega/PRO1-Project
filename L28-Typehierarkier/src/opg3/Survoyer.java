package opg3;

public class Survoyer extends Mechanic{
    private int weeklyInspections;

    public Survoyer(String name, String address, double hourlyWage, int apprenticeshipTestYear, int weeklyInspections) {
        super(name, address, hourlyWage, apprenticeshipTestYear);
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
