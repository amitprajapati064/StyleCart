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

        if (product == null) {
            System.out.println("Invalid product.");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        CartItem existingItem = findCartItem(product.getProductId());

        if (existingItem != null) {

            if (quantity > Integer.MAX_VALUE - existingItem.getQuantity()) {
                System.out.println("Quantity is too large.");
                return;
            }

            int newQuantity = existingItem.getQuantity() + quantity;

            if (newQuantity > product.getStockQuantity()) {
                System.out.println("Insufficient stock available.");
                return;
            }

            existingItem.setQuantity(newQuantity);

            System.out.println("Product quantity updated in cart.");

        } else {

            if (quantity > product.getStockQuantity()) {
                System.out.println("Insufficient stock available.");
                return;
            }

            items.add(new CartItem(product, quantity));

            System.out.println("Product added to cart successfully.");
        }
    }

    // Remove Product from Cart
    public void removeFromCart(String productId) {

        if (productId == null || productId.trim().isEmpty()) {
            System.out.println("Invalid Product ID.");
            return;
        }

        CartItem item = findCartItem(productId);

        if (item == null) {
            System.out.println("Product not found in cart.");
            return;
        }

        items.remove(item);

        System.out.println("Product removed from cart.");
    }

    // View Cart
    public void viewCart() {

        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n================ YOUR CART ================");

        for (CartItem item : items) {

            Product product = item.getProduct();

            BigDecimal originalPrice = BigDecimal.valueOf(product.getPrice())
                    .setScale(2, RoundingMode.HALF_UP);

            System.out.println("-------------------------------------------");
            System.out.println("Product ID      : " + product.getProductId());
            System.out.println("Product Name    : " + product.getProductName());
            System.out.println("Brand           : " + product.getBrand());
            System.out.println("Original Price  : ₹" + originalPrice);
            System.out.println("Discount        : " + product.getDiscount() + "%");
            System.out.println("Quantity        : " + item.getQuantity());
            System.out.println("Subtotal        : ₹" + item.getSubtotal());
        }

        System.out.println("-------------------------------------------");
        System.out.println("Grand Total     : ₹" + getCartTotal());
        System.out.println("===========================================");
    }

    // Calculate Cart Total
    public BigDecimal getCartTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items) {
            total = total.add(item.getSubtotal());
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    // Find Cart Item
    private CartItem findCartItem(String productId) {

        if (productId == null) {
            return null;
        }

        for (CartItem item : items) {

            if (item.getProduct().getProductId()
                    .equalsIgnoreCase(productId.trim())) {
                return item;
            }
        }

        return null;
    }

    // Update Product Quantity
    public void updateQuantity(String productId, int newQuantity) {

        if (productId == null || productId.trim().isEmpty()) {
            System.out.println("Invalid Product ID.");
            return;
        }

        if (newQuantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        CartItem item = findCartItem(productId);

        if (item == null) {
            System.out.println("Product not found in cart.");
            return;
        }

        Product product = item.getProduct();

        if (newQuantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock available.");
            return;
        }

        item.setQuantity(newQuantity);

        System.out.println("Cart quantity updated successfully.");
    }

    // Checkout
    public void checkout(Scanner sc) {

        if (sc == null) {
            System.out.println("Invalid input scanner.");
            return;
        }

        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n================ CHECKOUT ================");

        viewCart();

        System.out.println("\nOrder Total: ₹" + getCartTotal());

        String confirmation;

        while (true) {

            System.out.print("Confirm order? (Y/N): ");

            confirmation = sc.next().trim();

            if (confirmation.equalsIgnoreCase("Y")
                    || confirmation.equalsIgnoreCase("N")) {
                break;
            }

            System.out.println("Invalid input. Please enter Y or N.");
        }

        if (confirmation.equalsIgnoreCase("N")) {
            System.out.println("Checkout cancelled.");
            return;
        }

        // Validate stock for all products before deducting
        for (CartItem item : items) {

            Product product = item.getProduct();

            if (item.getQuantity() > product.getStockQuantity()) {
                System.out.println(
                        "Checkout failed. Insufficient stock for: "
                                + product.getProductName()
                );
                return;
            }
        }

        // Deduct stock after successful validation
        for (CartItem item : items) {

            Product product = item.getProduct();

            product.reduceStock(item.getQuantity());
        }

        System.out.println("\nOrder placed successfully!");
        System.out.println("Amount Paid: ₹" + getCartTotal());

        items.clear();

        System.out.println("Thank you for shopping with Myntra!");
    }
}
