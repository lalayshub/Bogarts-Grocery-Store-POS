package logic;

import Product.ProductsCatalog;

import java.util.List;

public class SalesHistoryAndProductListLogic {

    private final ProductsCatalog catalog = ProductsCatalog.getInstance();
    private List<ProductsCatalog.Item> currentResults;
    private double totalSales = 145.25;

    public SalesHistoryAndProductListLogic() {
        this.currentResults = catalog.getItems();
    }

    public List<ProductsCatalog.Item> searchProducts(String keyword) {
        currentResults = catalog.search(keyword);
        return currentResults;
    }

    public ProductsCatalog.Item getProductAt(int rowIndex) {
        if (currentResults == null || rowIndex < 0 || rowIndex >= currentResults.size()) {
            return null;
        }
        return currentResults.get(rowIndex);
    }

    public boolean addStockAt(int rowIndex, int qtyToAdd) {
        ProductsCatalog.Item item = getProductAt(rowIndex);
        if (item == null || qtyToAdd <= 0) {
            return false;
        }
        return catalog.addStock(item, qtyToAdd);
    }

    public String getProductRowText(int rowIndex) {
        ProductsCatalog.Item item = getProductAt(rowIndex);
        return (item == null) ? "" : item.formatRow();
    }

    public int getResultCount() {
        return (currentResults == null) ? 0 : currentResults.size();
    }

    public String getDefaultSampleSaleRow() {
        return "000000001 | 10/13/2026 | GRPF43267 | Php 145.25";
    }

    public void addSaleAmount(double amount) {
        if (amount > 0) {
            totalSales += amount;
        }
    }

    public String getFormattedTotalSales() {
        return String.format("Total Sales: Php %.2f", totalSales);
    }

    // --- MOCK METHODS PARA SA TESTING HABANG WALA PA ANG IBANG INTERFACES ---
    public boolean mockSimulateSale(String itemId, int qtySold, double saleAmount) {
        if (!catalog.deductStock(itemId, qtySold)) {
            return false;
        }
        if (saleAmount > 0) {
            totalSales += saleAmount;
        }
        return true;
    }

    public String mockFilterSalesSummary(String from, String to) {
        String f = (from == null || from.trim().isEmpty() || from.trim().equalsIgnoreCase("mm/dd/yyyy"))
                ? "all" : from.trim();
        String t = (to == null || to.trim().isEmpty() || to.trim().equalsIgnoreCase("mm/dd/yyyy"))
                ? "all" : to.trim();
        return "000000001 | 10/13/2026 | GRPF43267 | Php 145.25 (" + f + " - " + t + ")";
    }
}