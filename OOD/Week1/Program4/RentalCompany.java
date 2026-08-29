import java.util.ArrayList;
import java.util.List;

public class RentalCompany {

    private List<Vehicle> fleet; // stores all vehicles in the company

    public RentalCompany() {
        fleet = new ArrayList<>(); // starts with an empty fleet
    }

    public void addVehicleToFleet(Vehicle vehicle) {
        fleet.add(vehicle); // adds a vehicle to the fleet
    }

    public void displayFleet() {

        System.out.println("Current Fleet:"); // prints the fleet heading

        for (Vehicle vehicle : fleet) { // goes through every vehicle
            vehicle.displayVehicleInfo(); // prints each vehicle's information
        }
    }

    public void displayAllRentalTerms() {

        System.out.println("Rental Terms:"); // prints the rental terms heading

        for (Vehicle vehicle : fleet) { // goes through every vehicle

            Rentable rentableVehicle = (Rentable) vehicle; // lets the vehicle use Rentable methods

            System.out.println(rentableVehicle.getRentalTerms()); // prints the correct terms for the vehicle
        }
    }
}