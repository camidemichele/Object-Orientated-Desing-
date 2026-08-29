public abstract class Employee { // parent class for all employees

    protected String name; // stores the employee's name
    protected int id; // stores the employee's id

    public Employee(String name, int id) { // constructor sets the name and id
        this.name = name; // saves the employee's name
        this.id = id; // saves the employee's id
    }

    public void displayInfo() { // displays basic employee information
        System.out.println("Name: " + name); // prints the employee's name
        System.out.println("ID: " + id); // prints the employee's id
    }
}
