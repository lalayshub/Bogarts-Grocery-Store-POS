package Logic;

import Logic.Product;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProductFileHandler {

    private static final String FILE_PATH =
            "data/products.txt";

    public static void initializeFile() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(FILE_PATH);

        if (file.exists()) {
            return;
        }

        try (PrintWriter writer =
                     new PrintWriter(
                             new FileWriter(file))) {

            writer.println("ITM01|Fresh Milk|145.25");
            writer.println("ITM02|Coffee|37.00");
            writer.println("ITM03|Sugar|55.00");
            writer.println("ITM04|Biscuits|74.50");
            writer.println("ITM05|Shampoo|145.00");
            writer.println("ITM06|Soap|30.00");
            writer.println("ITM07|Laundry Detergent|210.35");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error creating product file."
            );

        }
    }

    public static ArrayList<Product> loadProducts() {

        ArrayList<Product> products =
                new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts =
                        line.split("\\|");

                if (parts.length == 3) {

                    String id = parts[0];

                    String name = parts[1];

                    double price =
                            Double.parseDouble(
                                    parts[2]);

                    products.add(
                            new Product(
                                    id,
                                    name,
                                    price
                            )
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error loading products: "
                            + e.getMessage()
            );
        }

        return products;
    }

    public static void saveProducts(
            ArrayList<Product> products) {

        try (PrintWriter writer =
                     new PrintWriter(
                             new FileWriter(FILE_PATH))) {

            for (Product p : products) {

                writer.println(
                        p.getId()
                        + "|"
                        + p.getName()
                        + "|"
                        + p.getPrice()
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error saving products: "
                            + e.getMessage()
            );
        }
    }

    public static void addProduct(
            Product product) {

        ArrayList<Product> products =
                loadProducts();

        products.add(product);

        saveProducts(products);
    }
}
