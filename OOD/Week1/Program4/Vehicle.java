public abstract class Vehicle {

    protected String make; // stores the vehicle's brand
    protected String model; // stores the vehicle's model
    protected int year; // stores the vehicle's year
    protected double dailyRate; // stores the price per day

    public Vehicle(String make, String model, int year, double dailyRate) {
        this.make = make; // saves the make
        this.model = model; // saves the model
        this.year = year; // saves the year
        this.dailyRate = dailyRate; // saves the daily price
    }

    public void displayVehicleInfo() {
        System.out.println(year + " " + make + " " + model
                + " - $" + dailyRate + "/day"); // prints the vehicle information
    }
}