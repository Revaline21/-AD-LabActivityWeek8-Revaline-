package week;


public class Hourly extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public Hourly(String name, String id, double rate, int hours) {
        super(name, id);
        this.hourlyRate = rate;
        this.hoursWorked = hours;
    }

    @Override
    public double getPaymentAmount() {
        return hourlyRate * hoursWorked;
    }
}