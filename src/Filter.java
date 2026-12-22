import java.util.ArrayList;

public class Filter {

    private final Product[] products;

    public Filter(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Filter by Maximum Price
    //==================================================================================================================

    Product[] filter(double maxPrice) {

        if (maxPrice < 0) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Price Range
    //==================================================================================================================

    Product[] filter(double minPrice, double maxPrice) {

        if (minPrice < 0 || maxPrice < 0 || minPrice > maxPrice) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Brand and Maximum Price
    //==================================================================================================================

    Product[] filter(Brand brand, double maxPrice) {

        if (brand == null || maxPrice < 0) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand && product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Brand, Size and Category
    //==================================================================================================================

    Product[] filter(Brand brand, Size size, Category category) {

        if (brand == null || size == null || category == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getSize() == size &&
                    product.getCategory() == category) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Maximum Price and Minimum Discount
    //==================================================================================================================

    Product[] filter(double maxPrice, int minDiscount) {

        if (maxPrice < 0 || minDiscount < 0 || minDiscount > 100) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getPrice() <= maxPrice &&
                    product.getDiscount() >= minDiscount) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Minimum Rating and Minimum Price
    //==================================================================================================================

    Product[] filter(float minRating, int minPrice) {

        if (minRating < 0 || minRating > 5 || minPrice < 0) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getRating() >= minRating &&
                    product.getPrice() >= minPrice) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Availability
    //==================================================================================================================

    Product[] filter(boolean availability) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.isInStock() == availability) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Brand
    //==================================================================================================================

    Product[] filterByBrand(Brand brand) {

        if (brand == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Category
    //==================================================================================================================

    Product[] filterByCategory(Category category) {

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
    // Filter by Size
    //==================================================================================================================

    Product[] filterBySize(Size size) {

        if (size == null) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getSize() == size) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Color
    //==================================================================================================================

    Product[] filterByColor(String color) {

        if (color == null || color.trim().isEmpty()) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getColor().equalsIgnoreCase(color.trim())) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Minimum Rating
    //==================================================================================================================

    Product[] filterByMinimumRating(float minRating) {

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
    // Filter by Minimum Discount
    //==================================================================================================================

    Product[] filterByMinimumDiscount(int minDiscount) {

        if (minDiscount < 0 || minDiscount > 100) {
            return new Product[0];
        }

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getDiscount() >= minDiscount) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }
}
