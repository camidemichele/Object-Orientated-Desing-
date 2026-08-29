public class HourlyEmployee extends Employee implements Payable { // hourly employee extends Employee and uses Payable

    private double hoursWorked; // stores the hours worked
    private double hourlyRate; // stores the pay rate per hour

    public HourlyEmployee(String name, int id, double hoursWorked, double hourlyRate) { // constructor for hourly employee
        super(name, id); // calls the Employee constructor
        this.hoursWorked = hoursWorked; // saves the hours worked
        this.hourlyRate = hourlyRate; // saves the hourly rate
    }

    @Override
    public double calculatePay() { // calculates the employee's pay
        return hoursWorked * hourlyRate; // multiplies hours by the hourly rate
    }

    @Override
    public String getPayDetails() { // gives the details about the pay
        return String.format(
            "%s is paid $%.2f (%.1f hours at $%.1f/hr).",
            name, calculatePay(), hoursWorked, hourlyRate
        ); // returns the pay information
    }
}
