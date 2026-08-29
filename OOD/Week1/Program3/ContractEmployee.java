public class ContractEmployee extends Employee implements Payable { // contract employee extends Employee and uses Payable

    private double contractFee; // stores the flat contract fee

    public ContractEmployee(String name, int id, double contractFee) { // constructor for contract employee
        super(name, id); // calls the Employee constructor
        this.contractFee = contractFee; // saves the contract fee
    }

    @Override
    public double calculatePay() { // calculates the employee's pay
        return contractFee; // returns the flat contract fee
    }

    @Override
    public String getPayDetails() { // gives the details about the pay
        return String.format(
            "%s is paid a flat contract fee of $%.2f.",
            name, contractFee
        ); // returns the pay information
    }
}
