package opg3;

public class WorkingBoy extends Employee{
    public WorkingBoy(String name, String address, double hourlyWage) {
        super(name, address, hourlyWage);
    }

    @Override
    public double weeklySalary() {
        return getHourlyWage() * 25;
    }
}
