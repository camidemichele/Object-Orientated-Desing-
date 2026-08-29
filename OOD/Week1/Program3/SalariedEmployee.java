public class SalariedEmployee extends Employee implements Payable { // salaried employee extends Employee and uses Payable

    private double annualSalary; // stores the yearly salary

    public SalariedEmployee(String name, int id, double annualSalary) { // constructor for salaried employee
        super(name, id); // calls the Employee constructor
        this.annualSalary = annualSalary; // saves the yearly salary
    }

    @Override
    public double calculatePay() { // calculates the monthly pay
        return annualSalary / 12; // divides the yearly salary by 12
    }

    @Override
    public String getPayDetails() { // gives the details about the pay
        return String.format(
            "%s is paid $%.2f monthly (annual salary / 12).",
            name, calculatePay()
        ); // returns the pay information
    }
}
