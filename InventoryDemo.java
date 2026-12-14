public class InventoryDemo {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        inventory.addItem(new Item("P101", "Laptop", 50000, 5));
        inventory.addItem(new Item("P102", "Mouse", 500, 20));
        inventory.addItem(new Item("P103", "Keyboard", 1000, 3));
        inventory.addItem(new Item("P104", "Monitor", 12000, 8));
        inventory.addItem(new Item("P105", "USB Cable", 200, 2));

        inventory.displayItems();

        inventory.sortByName();

        inventory.sortByPrice();

        inventory.sortByQuantity();

        inventory.lowStockReport();
    }
}
