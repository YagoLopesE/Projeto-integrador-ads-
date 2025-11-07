package model;
import java.time.LocalDateTime;

public class StockMovement {
    private final String productId;
    private final MovementType type;
    private final int quantity;
    private final LocalDateTime timestamp;
    private final String note; // ex.: NF-e 123, pedido #456

    public StockMovement(String productId, MovementType type, int quantity, String note) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity deve ser positivo");
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.timestamp = LocalDateTime.now();
        this.note = note;
    }

    public String getProductId() { return productId; }
    public MovementType getType() { return type; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getNote() { return note; }

    @Override
    public String toString() {
        return "StockMovement{" +
                "productId='" + productId + ''' +
                ", type=" + type +
                ", quantity=" + quantity +
                ", timestamp=" + timestamp +
                ", note='" + note + ''' +
                '}';
    }
}
