import java.math.BigDecimal;
import java.math.RoundingMode;

public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.product = product;
        this.quantity = quantity;
    }

    // Getter Methods
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Update Quantity
    public void setQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.quantity = quantity;
    }

    // Calculate Subtotal
    public BigDecimal getSubtotal() {

        return product.getFinalPrice().multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }
}
