
public class Item {

    private String itemCode;
    private String name;
    private double price;
    private int quantity;

    public Item(String itemCode, String name, double price, int quantity) {
        this.itemCode = itemCode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemCode() {
        return itemCode;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void display() {
        System.out.printf("%-12s %-15s %10.2f %10d%n",
                itemCode, name, price, quantity);
    }
}
