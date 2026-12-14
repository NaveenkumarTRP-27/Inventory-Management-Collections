import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Inventory {

    private HashMap<String, Item> items = new HashMap<>();

    public void addItem(Item item) {
        items.put(item.getItemCode(), item);
        System.out.println("Item added successfully.");
    }

    public void displayItems() {

        System.out.println("\n----- INVENTORY LIST -----");

        System.out.printf("%-12s %-15s %10s %10s%n",
                "Item Code", "Name", "Price", "Quantity");

        for (Item item : items.values()) {
            item.display();
        }
    }

    public void sortByName() {

        ArrayList<Item> list = new ArrayList<>(items.values());

        Collections.sort(list,
                Comparator.comparing(Item::getName));

        System.out.println("\n----- SORTED BY NAME -----");

        for (Item item : list) {
            item.display();
        }
    }

    public void sortByPrice() {

        ArrayList<Item> list = new ArrayList<>(items.values());

        Collections.sort(list,
                Comparator.comparingDouble(Item::getPrice));

        System.out.println("\n----- SORTED BY PRICE -----");

        for (Item item : list) {
            item.display();
        }
    }

    public void sortByQuantity() {

        ArrayList<Item> list = new ArrayList<>(items.values());

        Collections.sort(list,
                Comparator.comparingInt(Item::getQuantity));

        System.out.println("\n----- SORTED BY QUANTITY -----");

        for (Item item : list) {
            item.display();
        }
    }

    public void lowStockReport() {

        System.out.println("\n----- LOW STOCK REPORT -----");

        boolean found = false;

        for (Item item : items.values()) {

            if (item.getQuantity() < 5) {
                item.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock items.");
        }
    }
}
