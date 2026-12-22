
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Product {

    private final String productId;
    private final String productName;
    private final String description;

    private final Brand brand;
    private final Category category;

    private final double price;
    private final int discount;

    private final Size size;
    private final String color;

    private final float rating;
    private int stockQuantity;

    //==================================================================================================================
    // Constructor
    //==================================================================================================================

    public Product(String productId, String productName, String description,
                   Brand brand, Category category, double price,
                   Size size, String color, int discount,
                   float rating, int stockQuantity) {

        // Validate Product ID
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }

        // Validate Product Name
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product Name cannot be empty.");
        }

        // Validate Description
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Product Description cannot be empty.");
        }

        // Validate Brand
        if (brand == null) {
            throw new IllegalArgumentException("Brand cannot be null.");
        }

        // Validate Category
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null.");
        }

        // Validate Price
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                    "Product price must be a valid positive number."
            );
        }

        // Validate Size
        if (size == null) {
            throw new IllegalArgumentException("Size cannot be null.");
        }

        // Validate Color
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Product color cannot be empty.");
        }

        // Validate Discount
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100."
            );
        }

        // Validate Rating
        if (!Float.isFinite(rating) || rating < 0.0f || rating > 5.0f) {
            throw new IllegalArgumentException(
                    "Rating must be between 0 and 5."
            );
        }

        // Validate Stock Quantity
        if (stockQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative."
            );
        }

        // Initialize Product Details
        this.productId = productId.trim();
        this.productName = productName.trim();
        this.description = description.trim();

        this.brand = brand;
        this.category = category;

        this.price = price;
        this.discount = discount;

        this.size = size;
        this.color = color.trim();

        this.rating = rating;
        this.stockQuantity = stockQuantity;
    }

    //==================================================================================================================
    // Getter Methods
    //==================================================================================================================

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getDescription() {
        return description;
    }

    public Brand getBrand() {
        return brand;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public Size getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public int getDiscount() {
        return discount;
    }

    public float getRating() {
        return rating;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    //==================================================================================================================
    // Stock Management
    //==================================================================================================================

    // Check Stock Availability
    public boolean isInStock() {
        return stockQuantity > 0;
    }

    // Reduce Product Stock
    public boolean reduceStock(int quantity) {

        if (quantity <= 0 || quantity > stockQuantity) {
            return false;
        }

        stockQuantity -= quantity;

        return true;
    }

    //==================================================================================================================
    // Price Calculation
    //==================================================================================================================

    // Calculate Discounted Price
    public BigDecimal getFinalPrice() {

        BigDecimal originalPrice = BigDecimal.valueOf(price);

        BigDecimal remainingPercentage =
                BigDecimal.valueOf(100L - discount);

        return originalPrice.multiply(remainingPercentage)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    //==================================================================================================================
    // Display Method
    //==================================================================================================================

    public void display() {

        System.out.println("-------------------------------------------");
        System.out.println("Product ID    : " + productId);
        System.out.println("Product Name  : " + productName);
        System.out.println("Description   : " + description);
        System.out.println("Brand         : " + brand);
        System.out.println("Category      : " + category);

        System.out.println("Original Price: Rs. "
                + BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP));

        System.out.println("Discount      : " + discount + "%");
        System.out.println("Final Price   : Rs. " + getFinalPrice());

        System.out.println("Size          : " + size);
        System.out.println("Color         : " + color);
        System.out.println("Rating        : " + rating);
        System.out.println("Stock         : " + stockQuantity);
        System.out.println("In Stock      : " + isInStock());

        System.out.println("-------------------------------------------");
    }
}
