import java.util.ArrayList;

public class Cafe {

    private ArrayList<MenuItem> menu; // keeps all the menu items

    public Cafe() {
        menu = new ArrayList<>(); // makes an empty menu
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item); // adds an item to the menu
    }

    public void placeOrder(Order order) {
        order.calculateTotal(); // calculates the order total
    }

    public void displayMenu() {

        for (MenuItem item : menu) {
            item.displayItemInfo(); // prints each menu item
        }
    }
}