import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name; // stores the customer's name
    private List<Vehicle> rentalHistory; // stores the vehicles the customer rented

    public Customer(String name) {
        this.name = name; // saves the customer's name
        rentalHistory = new ArrayList<>(); // starts with an empty rental history
    }

    public void rentVehicle(Vehicle vehicle) {
        rentalHistory.add(vehicle); // adds the vehicle to the customer's history
    }

    public double getTotalSpent(int days) {

        double total = 0; // starts the total at zero

        for (Vehicle vehicle : rentalHistory) { // goes through each rented vehicle

            Rentable rentableVehicle = (Rentable) vehicle; // lets the vehicle use Rentable methods

            total = total + rentableVehicle.calculateRentalCost(days); // adds each rental cost
        }

        return total; // sends back the final total
    }
}