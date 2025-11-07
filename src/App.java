import model.*;
import service.InventoryService;

public class App {
    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();

        // Cadastro de produtos
        inventory.addProduct(new Product("SKU-001", "Mouse Óptico", Category.ELETRONICOS, 10, 59.90, "A3-B"));
        inventory.addProduct(new Product("SKU-002", "Camiseta Algodão", Category.ROUPAS, 5, 39.90, "B1-C"));

        // Entrada
        inventory.receive("SKU-001", 20, "NF-e 12345");
        inventory.receive("SKU-002", 10, "NF-e 12346");

        // Saída
        inventory.sell("SKU-001", 8, "Pedido #9001");
        inventory.sell("SKU-002", 4, "Pedido #9002");

        // Relatórios
        System.out.println("Produtos de baixo estoque (<= 5): " + inventory.listLowStock(5));
        System.out.println("Produtos com excesso (>= 20): " + inventory.listOverstock(20));
        System.out.println("Valor total em estoque: " + inventory.totalInventoryValue());

        // Histórico
        System.out.println("Movimentações do SKU-001: " + inventory.movementHistory("SKU-001"));
    }
}
