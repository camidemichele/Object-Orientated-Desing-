public class CafeTest {

    public static void main(String[] args) {

        Cafe cafe = new Cafe();

        MenuItem coffee = new MenuItem("Coffee", 3.50, "Beverage");
        MenuItem sandwich = new MenuItem("Sandwich", 7.00, "Food");
        MenuItem cookie = new MenuItem("Cookie", 2.00, "Food");

        cafe.addMenuItem(coffee);
        cafe.addMenuItem(sandwich);
        cafe.addMenuItem(cookie);

        cafe.displayMenu();

        Order order = new Order();

        order.addItem(coffee);
        order.addItem(sandwich);
        order.addItem(cookie);

        System.out.println();

        cafe.placeOrder(order);
    }
}