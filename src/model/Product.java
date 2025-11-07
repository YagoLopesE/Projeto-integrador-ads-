package model;
import java.util.Objects;

public class Product {
    private final String id;           // SKU ou código
    private String name;
    private Category category;
    private int quantity;              // quantidade em estoque
    private double price;              // preço unitário
    private String location;           // localização no depósito (ex.: Aisle 3 / Shelf B)

    public Product(String id, String name, Category category, int quantity, double price, String location) {
        this.id = Objects.requireNonNull(id, "id não pode ser null");
        this.name = Objects.requireNonNull(name, "name não pode ser null");
        this.category = Objects.requireNonNull(category, "category não pode ser null");
        if (quantity < 0) throw new IllegalArgumentException("quantity não pode ser negativa");
        if (price < 0) throw new IllegalArgumentException("price não pode ser negativo");
        this.quantity = quantity;
        this.price = price;
        this.location = location == null ? "" : location;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getLocation() { return location; }

    public void setName(String name) { this.name = name; }
    public void setCategory(Category category) { this.category = category; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("price não pode ser negativo");
        this.price = price;
    }
    public void setLocation(String location) { this.location = location; }

    public void addStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount deve ser positivo");
        this.quantity += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount deve ser positivo");
        if (amount > this.quantity) throw new IllegalArgumentException("estoque insuficiente");
        this.quantity -= amount;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + ''' +
                ", name='" + name + ''' +
                ", category=" + category +
                ", quantity=" + quantity +
                ", price=" + price +
                ", location='" + location + ''' +
                '}';
    }
}
