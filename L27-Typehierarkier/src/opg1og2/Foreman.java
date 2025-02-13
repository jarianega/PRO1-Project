package opg1og2;

public class Foreman extends Mechanic{
    private int appointmentForemanYear;
    private double paySupplement;

    public Foreman(String name, String address, int apprenticeshipTestYear, double hourlyWage, int appointmentForemanYear, double paySupplement) {
        super(name, address, apprenticeshipTestYear, hourlyWage);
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
