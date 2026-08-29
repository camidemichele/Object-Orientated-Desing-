public class Main {

    public static void main(String[] args) {

        Cafe cafe = new Cafe(); // makes the cafe

        MenuItem cappuccino = new MenuItem("Cappuccino", 3.50, "Beverage"); // makes a drink
        MenuItem bagel = new MenuItem("Bagel", 2.75, "Food"); // makes a bagel
        MenuItem muffin = new MenuItem("Blueberry Muffin", 3.25, "Food"); // makes a muffin

        cafe.addMenuItem(cappuccino); // adds cappuccino to the menu
        cafe.addMenuItem(bagel); // adds bagel to the menu
        cafe.addMenuItem(muffin); // adds muffin to the menu

        System.out.println("Café Menu:"); // prints the menu title
        cafe.displayMenu(); // shows the menu

        Order order = new Order(); // makes a new order

        order.addItem(cappuccino); // adds cappuccino to the order
        order.addItem(muffin); // adds muffin to the order

        System.out.println("Order Details:"); // prints the order title
        order.displayOrderDetails(); // shows the order details

        cafe.placeOrder(order); // places the order
    }
}