package opg3;

public class Foreman extends Employee{
    private int appointmentForemanYear;
    private double paySupplement;

    public Foreman(String name, String address, double hourlyWage, int appointmentForemanYear, double paySupplement) {
        super(name, address, hourlyWage);
        this.appointmentForemanYear = appointmentForemanYear;
        this.paySupplement = paySupplement;
    }

    public int getAppointmentForemanYear() {
        return appointmentForemanYear;
    }

    public double getPaySupplement() {
        return paySupplement;
    }

    @Override
    public double weeklySalary() {
        return super.weeklySalary() + paySupplement * 4;
    }
}
