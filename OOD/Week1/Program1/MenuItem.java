public class MenuItem {

    private String name;        // keeps the name
    private double price;       // keeps the price
    private String category;    // keeps the category

    public MenuItem(String name, double price, String category) {
        this.name = name;          // sets the name
        this.price = price;        // sets the price
        this.category = category;  // sets the category
    }

    public String getName() {
        return name;               // gets the name
    }

    public void setName(String name) {
        this.name = name;          // changes the name
    }

    public double getPrice() {
        return price;              // gets the price
    }

    public void setPrice(double price) {
        this.price = price;        // changes the price
    }

    public String getCategory() {
        return category;           // gets the category
    }

    public void setCategory(String category) {
        this.category = category;  // changes the category
    }

    public void displayItemInfo() {
        System.out.println(name + " - $" + price + " - " + category); // prints the item
    }
}
