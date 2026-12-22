
import java.util.Arrays;
import java.util.Comparator;

public class Sort {

    private final Product[] products;

    public Sort(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Sort products by price: Low to High
    //==================================================================================================================

    public Product[] sortByPriceLowToHigh() {

        if (products == null || products.length == 0) {
            return new Product[0];
        }

        Product[] sortedProducts = Arrays.copyOf(products, products.length);

        Arrays.sort(sortedProducts, Comparator.comparingDouble(Product::getPrice));

        return sortedProducts;
    }

    //==================================================================================================================
    // Sort products by price: High to Low
    //==================================================================================================================

    public Product[] sortByPriceHighToLow() {

        if (products == null || products.length == 0) {
            return new Product[0];
        }

        Product[] sortedProducts = Arrays.copyOf(products, products.length);

        Arrays.sort(sortedProducts, Comparator.comparingDouble(Product::getPrice).reversed());

        return sortedProducts;
    }

    //==================================================================================================================
    // Sort products by Rating: High to Low
    //==================================================================================================================

    public Product[] sortByRatingHighToLow() {

        if (products == null || products.length == 0) {
            return new Product[0];
        }

        Product[] sortedProducts = Arrays.copyOf(products, products.length);

        Arrays.sort(sortedProducts, Comparator.comparingDouble(Product::getRating).reversed());

        return sortedProducts;
    }

    //==================================================================================================================
    // Sort products by Discount: High to Low
    //==================================================================================================================

    public Product[] sortByDiscountHighToLow() {

        if (products == null || products.length == 0) {
            return new Product[0];
        }

        Product[] sortedProducts = Arrays.copyOf(products, products.length);

        Arrays.sort(sortedProducts, Comparator.comparingInt(Product::getDiscount).reversed());

        return sortedProducts;
    }
}
