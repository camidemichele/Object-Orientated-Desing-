import java.util.ArrayList;

public class Order {

    private ArrayList<MenuItem> items; // keeps the items in the order

    public Order() {
        items = new ArrayList<>(); // makes an empty order
    }

    public void addItem(MenuItem item) {
        items.add(item); // adds an item to the order
    }

    public double calculateTotal() {
        double total = 0; // starts the total at zero

        for (MenuItem item : items) {
            total = total + item.getPrice(); // adds each item's price
        }

        return total; // gives back the total
    }

    public void displayOrderDetails() {

        for (MenuItem item : items) {
            item.displayItemInfo(); // prints each item in the order
        }

        System.out.println("Total: $" + calculateTotal()); // prints the total
    }
}