import java.util.ArrayList; // lets us use ArrayList
import java.util.List; // lets us use the List type

public class PayrollSystem { // manages the employees in the payroll system

    private List<Payable> employees; // stores all payable employees

    public PayrollSystem() { // constructor creates the employee list
        employees = new ArrayList<>(); // creates an empty ArrayList
    }

    public void addEmployee(Payable employee) { // adds an employee to the list
        employees.add(employee); // puts the employee into the list
    }

    public void processPayroll() { // processes the payroll for every employee
        for (Payable employee : employees) { // goes through each employee
            System.out.println(employee.getPayDetails()); // prints the employee's pay details
        }
    }

    public double totalPayrollCost() { // calculates the total payroll
        double total = 0; // starts the total at zero

        for (Payable employee : employees) { // goes through each employee
            total += employee.calculatePay(); // adds each employee's pay to the total
        }

        return total; // returns the total payroll cost
    }
}
