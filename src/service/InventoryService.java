package service;

import model.Product;
import model.Category;
import model.StockMovement;
import model.MovementType;

import java.util.*;
import java.util.stream.Collectors;

// Serviço simples em memória para cadastro, consulta e movimentações
public class InventoryService {
    private final Map<String, Product> products = new HashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    // Cadastro de produto
    public void addProduct(Product product) {
        if (products.containsKey(product.getId())) {
            throw new IllegalArgumentException("Já existe produto com id: " + product.getId());
        }
        products.put(product.getId(), product);
    }

    // Consulta por id
    public Optional<Product> getProductById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    // Consulta por categoria
    public List<Product> getProductsByCategory(Category category) {
        return products.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }

    // Atualização de estoque: entrada
    public void receive(String productId, int quantity, String note) {
        Product p = products.get(productId);
        if (p == null) throw new NoSuchElementException("Produto não encontrado: " + productId);
        p.addStock(quantity);
        movements.add(new StockMovement(productId, MovementType.ENTRADA, quantity, note));
    }

    // Atualização de estoque: saída (venda)
    public void sell(String productId, int quantity, String note) {
        Product p = products.get(productId);
        if (p == null) throw new NoSuchElementException("Produto não encontrado: " + productId);
        p.removeStock(quantity);
        movements.add(new StockMovement(productId, MovementType.SAIDA, quantity, note));
    }

    // Relatório: produtos com estoque baixo (<= threshold)
    public List<Product> listLowStock(int threshold) {
        return products.values().stream()
                .filter(p -> p.getQuantity() <= threshold)
                .sorted(Comparator.comparingInt(Product::getQuantity))
                .collect(Collectors.toList());
    }

    // Relatório: excesso de estoque (>= threshold)
    public List<Product> listOverstock(int threshold) {
        return products.values().stream()
                .filter(p -> p.getQuantity() >= threshold)
                .sorted((a,b) -> Integer.compare(b.getQuantity(), a.getQuantity()))
                .collect(Collectors.toList());
    }

    // Histórico de movimentações por produto
    public List<StockMovement> movementHistory(String productId) {
        return movements.stream()
                .filter(m -> m.getProductId().equals(productId))
                .collect(Collectors.toList());
    }

    // Valor total em estoque
    public double totalInventoryValue() {
        return products.values().stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    // Listagem geral
    public List<Product> listAllProducts() {
        return new ArrayList<>(products.values());
    }
}
