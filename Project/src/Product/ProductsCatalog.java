package Product;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
import java.util.ArrayList;
import java.util.List;

public class ProductsCatalog {

    private static ProductsCatalog instance;

    public static ProductsCatalog getInstance() {
        if (instance == null) {
            instance = new ProductsCatalog();
        }
        return instance;
    }

    public static class Item {
        public final String id;
        public final String name;
        public final double price; 
        public int stock;

        public Item(String id, String name, int stock, double price) {
            this.id = id;
            this.name = name;
            this.stock = stock;
            this.price = price;
        }

        public String formatRow() {
            return id + "     |       " + name + "        |  " + stock;
        }
    }

    private final List<Item> items = new ArrayList<>();

    public ProductsCatalog() {
        items.add(new Item("ITM01", "Fresh Milk", 100, 0.0));
        items.add(new Item("ITM02", "Coffee", 100, 0.0));
        items.add(new Item("ITM03", "Sugar", 100, 0.0));
        items.add(new Item("ITM04", "Biscuits", 100, 0.0));
        items.add(new Item("ITM05", "Shampoo", 100, 0.0));
        items.add(new Item("ITM06", "Soap", 100, 0.0));
        items.add(new Item("ITM07", "Laundry Detergent", 100, 0.0));
    }

    public List<Item> getItems() {
        return items;
    }

    public Item findById(String id) {
        if (id == null) return null;
        for (Item item : items) {
            if (item.id.equalsIgnoreCase(id.trim())) {
                return item;
            }
        }
        return null;
    }

    public boolean addStock(Item item, int qty) {
        if (item == null || qty <= 0) {
            return false;
        }
        item.stock += qty;
        return true;
    }

    public boolean deductStock(String itemId, int qty) {
        Item item = findById(itemId);
        if (item == null || qty <= 0 || item.stock < qty) {
            return false;
        }
        item.stock -= qty;
        return true;
    }

    public List<Item> search(String keyword) {
        String q = (keyword == null) ? "" : keyword.trim().toLowerCase();
        if (q.isEmpty()) {
            return items;
        }
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.id.toLowerCase().contains(q) || item.name.toLowerCase().contains(q)) {
                result.add(item);
            }
        }
        return result;
    }
}