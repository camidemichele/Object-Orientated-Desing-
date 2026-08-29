public class Motorcycle extends Vehicle implements Rentable {

    // sets up the motorcycle
    public Motorcycle(String make, String model, int year, double dailyRate) {
        super(make, model, year, dailyRate); // sends this info to Vehicle
    }

    // figures out the cost for the rental
    public double calculateRentalCost(int days) {
        return dailyRate * days + 15.0; // adds the $15 insurance fee
    }

    // explains the rental rules
    public String getRentalTerms() {
        return "Motorcycle rental requires a mandatory $15 insurance fee and a valid motorcycle license.";
    }

}