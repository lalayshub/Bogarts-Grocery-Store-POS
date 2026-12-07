package Logic;

import java.util.List;
import Product.ProductsCatalog;

public class ProductListLogic {

    private final ProductsCatalog catalog = ProductsCatalog.getInstance();
    private List<ProductsCatalog.Item> currentResults;

    public ProductListLogic() {
        catalog.syncStockFromFile();
        this.currentResults = catalog.getItems();
    }

    public List<ProductsCatalog.Item> searchProducts(String keyword) {
        catalog.syncStockFromFile();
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
        return catalog.addStockAndSave(item, qtyToAdd);
    }

    public String getProductRowText(int rowIndex) {
        ProductsCatalog.Item item = getProductAt(rowIndex);
        if (item == null) {
            return "";
        }
        return item.formatRow();
    }

    public int getResultCount() {
        if (currentResults == null) {
            return 0;
        }
        return currentResults.size();
    }
}
