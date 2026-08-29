public class RentalTest {

    public static void main(String[] args) {

        RentalCompany company = new RentalCompany();

        Car car = new Car("Toyota", "Camry", 2023, 45.0);
        Truck truck = new Truck("Ford", "F-150", 2022, 75.0);
        Motorcycle motorcycle = new Motorcycle("Honda", "CBR500R", 2024, 35.0);

        company.addVehicleToFleet(car);
        company.addVehicleToFleet(truck);
        company.addVehicleToFleet(motorcycle);

        company.displayFleet();

        System.out.println();

        company.displayAllRentalTerms();

        System.out.println();

        Customer customer = new Customer("Jordan");

        customer.rentVehicle(car);
        customer.rentVehicle(motorcycle);

        int days = 3;

        double total = customer.getTotalSpent(days);

        System.out.printf("Jordan's total for %d days: $%.2f%n", days, total);
    }
}