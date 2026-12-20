import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Scanner;

public class Cart {

    private final ArrayList<CartItem> items;

    // Constructor
    public Cart() {
        items = new ArrayList<>();
    }

    // Add Product to Cart
    public void addToCart(Product product, int quantity) {

        // Validate Product
        if (product == null) {
            System.out.println("Invalid product.");
            return;
        }

        // Validate quantity
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        // Check whether product already exists
        CartItem existingItem = findCartItem(product.getProductId());

        if (existingItem != null) {

            if (quantity > Integer.MAX_VALUE - existingItem.getQuantity()) {
                System.out.println("Quantity is too large.");
                return;
            }

            int updatedQuantity = existingItem.getQuantity() + quantity;

            // Check available stock
            if (updatedQuantity > product.getStockQuantity()) {
                System.out.println("Insufficient stock available.");
                return;
            }

            // Update existing quantity
            existingItem.setQuantity(updatedQuantity);

            System.out.println("Cart quantity updated successfully!");
            return;
        }

        // Check stock for a new product
        if (quantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock available.");
            return;
        }

        // Add new product
        CartItem item = new CartItem(product, quantity);
        items.add(item);

        System.out.println("Product added to cart successfully!");
    }

    // Remove Product from Cart
    public void removeFromCart(String productId) {

        // Validate Product ID
        if (productId == null || productId.isBlank()) {
            System.out.println("Invalid Product ID.");
            return;
        }

        // Find product in cart
        CartItem item = findCartItem(productId);

        if (item == null) {
            System.out.println("Product not found in cart.");
            return;
        }

        // Remove product
        items.remove(item);

        System.out.println("Product removed from cart successfully!");
    }

    // View Cart
    public void viewCart() {

        // Check whether cart is empty
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n========== YOUR SHOPPING CART ==========");

        for (CartItem item : items) {

            Product product = item.getProduct();

            System.out.println("----------------------------------------");
            System.out.println("Product ID   : " + product.getProductId());
            System.out.println("Product Name : " + product.getProductName());
            System.out.println("Brand        : " + product.getBrand());
            System.out.println("Price        : Rs. " + BigDecimal.valueOf(product.getPrice()).setScale(2, RoundingMode.HALF_UP));
            System.out.println("Discount     : " + product.getDiscount() + "%");
            System.out.println("Quantity     : " + item.getQuantity());
            System.out.println("Subtotal     : Rs. " + item.getSubtotal());
        }

        System.out.println("----------------------------------------");
        System.out.println("Grand Total  : Rs. " + getCartTotal());
        System.out.println("========================================");
    }

    // Calculate Cart Total
    public BigDecimal getCartTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items) {
            total = total.add(item.getSubtotal());
        }

        return total;
    }

    // Find Cart Item by Product ID
    private CartItem findCartItem(String productId) {

        for (CartItem item : items) {

            if (item.getProduct().getProductId().equalsIgnoreCase(productId)) {
                return item;
            }
        }

        return null;
    }

    // Update Product Quantity
    public void updateQuantity(String productId, int newQuantity) {

        // Validate Product ID
        if (productId == null || productId.isBlank()) {
            System.out.println("Invalid Product ID.");
            return;
        }

        // Validate quantity
        if (newQuantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        // Find product in cart
        CartItem item = findCartItem(productId);

        if (item == null) {
            System.out.println("Product not found in cart.");
            return;
        }

        // Check available stock
        if (newQuantity > item.getProduct().getStockQuantity()) {
            System.out.println("Insufficient stock available.");
            return;
        }

        // Update quantity
        item.setQuantity(newQuantity);

        System.out.println("Cart quantity updated successfully!");
    }

    // Checkout
    public void checkout(Scanner sc) {

        // Validate Scanner
        if (sc == null) {
            System.out.println("Invalid input scanner.");
            return;
        }

        // Check whether cart is empty
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        // Display order summary
        viewCart();

        System.out.println("\n========== ORDER CONFIRMATION ==========");
        System.out.println("Total Amount: Rs. " + getCartTotal());

        // Validate Order Confirmation
        String confirmation;

        while (true) {

            System.out.print("Confirm Order? (Y/N): ");
            confirmation = sc.next();

            if (confirmation.equalsIgnoreCase("Y") ||
                    confirmation.equalsIgnoreCase("N")) {
                break;
            }

            System.out.println("Invalid confirmation! Please enter Y or N.");
        }

        // Cancel order
        if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("Order cancelled.");
            return;
        }

        // Validate stock for all products first
        for (CartItem item : items) {

            if (item.getQuantity() > item.getProduct().getStockQuantity()) {

                System.out.println("Insufficient stock for: " + item.getProduct().getProductName());

                System.out.println("Order could not be placed.");
                return;
            }
        }

        // Deduct stock
        for (CartItem item : items) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        System.out.println("\nOrder placed successfully!");
        System.out.println("Amount Paid: Rs. " + getCartTotal());

        // Clear cart after successful order
        items.clear();

        System.out.println("Shopping cart cleared.");
    }
}
