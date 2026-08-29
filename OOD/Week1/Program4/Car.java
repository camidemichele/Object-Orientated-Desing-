public class Car extends Vehicle implements Rentable {

    public Car(String make, String model, int year, double dailyRate) {
        super(make, model, year, dailyRate); // sends the information to Vehicle
    }

    @Override
    public double calculateRentalCost(int days) {
        return dailyRate * days; // car cost is the daily rate times the days
    }

    @Override
    public String getRentalTerms() {
        return "Standard rental: 200 free miles per day, $0.25 per extra mile."; // car rental rules
    }
}