
import java.util.ArrayList;

public class Search {

    private final Product[] products;

    public Search(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Search by Product ID
    //==================================================================================================================

    Product[] searchByProductId(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getProductId().equalsIgnoreCase(productId.trim())) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Maximum Price
    //==================================================================================================================

    Product[] searchByBrandAndMaxPrice(Brand brand, double maxPrice) {

        if (brand == null || maxPrice < 0) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getPrice() <= maxPrice) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Category
    //==================================================================================================================

    Product[] searchByBrandAndCategory(Brand brand, Category category) {

        if (brand == null || category == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand && product.getCategory() == category) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand, Category and Size
    //==================================================================================================================

    Product[] searchByBrandCategoryAndSize(Brand brand, Category category, Size size) {

        if (brand == null || category == null || size == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getCategory() == category &&
                    product.getSize() == size) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Product Name
    //==================================================================================================================

    Product[] searchByProductName(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        String searchName = productName.trim().toLowerCase();

        for (Product product : products) {

            if (product.getProductName().toLowerCase().contains(searchName)) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Keyword in Product Name or Description or Color
    //==================================================================================================================

    Product[] searchByKeyword(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        String searchKeyword = keyword.trim().toLowerCase();

        for (Product product : products) {

            if (product.getProductName().toLowerCase().contains(searchKeyword) ||
                    product.getDescription().toLowerCase().contains(searchKeyword) ||
                    product.getColor().toLowerCase().contains(searchKeyword)) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Color
    //==================================================================================================================

    Product[] searchByColor(String color) {

        if (color == null || color.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        String searchColor = color.trim();

        for (Product product : products) {

            if (product.getColor().equalsIgnoreCase(searchColor)) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Category
    //==================================================================================================================

    Product[] searchByCategory(Category category) {

        if (category == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getCategory() == category) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Minimum Rating
    //==================================================================================================================

    Product[] searchByMinimumRating(float minRating) {

        if (minRating < 0 || minRating > 5) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getRating() >= minRating) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Color
    //==================================================================================================================

    Product[] searchByBrandAndColor(Brand brand, String color) {

        if (brand == null || color == null || color.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        String searchColor = color.trim();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getColor().equalsIgnoreCase(searchColor)) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }
}
