public class PayrollTest { // this class tests the payroll system

    public static void main(String[] args) { // main method starts the program

        PayrollSystem payroll = new PayrollSystem(); // creates the payroll system

        SalariedEmployee alice = // creates Alice as a salaried employee
            new SalariedEmployee("Alice", 101, 72000); // gives Alice her information

        HourlyEmployee ben = // creates Ben as an hourly employee
            new HourlyEmployee("Ben", 102, 80.0, 22.5); // gives Ben his information

        ContractEmployee chris = // this creates Chris as a contract employee
            new ContractEmployee("Chris", 103, 1500); // gives Chris his information

        payroll.addEmployee(alice); // adds Alice to payroll
        payroll.addEmployee(ben); // adds Ben to payroll
        payroll.addEmployee(chris); // adds Chris to payroll

        payroll.processPayroll(); // prints each employee's pay details

        System.out.printf( // prints the total payroll cost
            "Total payroll cost: $%.2f%n",
            payroll.totalPayrollCost()
        );
    }
}
