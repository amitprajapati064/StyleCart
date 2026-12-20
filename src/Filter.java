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

    Product[] filter(int minPrice, int maxPrice) {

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

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getColor().equalsIgnoreCase(color)) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Filter by Minimum Rating
    //==================================================================================================================

    Product[] filterByMinimumRating(float minRating) {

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

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getDiscount() >= minDiscount) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }
}
