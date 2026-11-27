package logic;

import Product.ProductsCatalog;

import java.util.List;

public class SalesHistoryAndProductListLogic {

    private final ProductsCatalog catalog = ProductsCatalog.getInstance();
    private List<ProductsCatalog.Item> currentResults;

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

    
}