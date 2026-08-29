public class Truck extends Vehicle implements Rentable {

    public Truck(String make, String model, int year, double dailyRate) {
        super(make, model, year, dailyRate); // sends the information to Vehicle
    }

    @Override
    public double calculateRentalCost(int days) {
        return (dailyRate * days) + 25; // adds a $25 mileage fee to the truck rental
    }

    @Override
    public String getRentalTerms() {
        return "Truck rental includes a flat $25 mileage fee. Late returns cost $50/hour."; // truck rental rules
    }
}