package Product;

import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class ProductsCatalog {

    private static ProductsCatalog instance;

    public static ProductsCatalog getInstance() {
        if (instance == null) {
            instance = new ProductsCatalog();
        }
        return instance;
    }

    public static class Item {

        public int getStock() {
            return stock;
        }

        public void setStock(int stock) {
            this.stock = stock;
        }
        public final String id;

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }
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

//// Neww Add for Stock Txt
    
    
    
    
    public void syncStockFromFile() {
        File file = new File("data/stock.txt");
        if (!file.exists()) {
            saveCatalogToFile();
            return;
        }

        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length >= 2) {
                    String fileId = parts[0].trim();
                    int fileStock = Integer.parseInt(parts[1].trim());
                    Item foundItem = findById(fileId);
                    if (foundItem != null) {
                        foundItem.setStock(fileStock);
                    }
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error syncing stock from stock.txt.");
        }
    }
    

    public void saveCatalogToFile() {
        try {
            File folder = new File("data");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            FileWriter writer = new FileWriter("data/stock.txt");
            for (int i = 0; i < items.size(); i++) {
                Item item = items.get(i);
                writer.write(item.getId() + "|" + item.getStock() + "\n");
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving stock to stock.txt.");
        }
    }

    public boolean addStockAndSave(Item item, int qty) {
        boolean added = addStock(item, qty);
        if (added) {
            saveCatalogToFile();
        }
        return added;
    }

    public boolean deductStockAndSave(String itemId, int qty) {
        boolean deducted = deductStock(itemId, qty);
        if (deducted) {
            saveCatalogToFile();
        }
        return deducted;
    }
}
