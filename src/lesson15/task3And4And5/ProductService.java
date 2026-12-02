package lesson15.task3And4And5;

import java.util.List;
import java.util.Optional;

public class ProductService {

    private final List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }
    // Возвращает Optional с найденным товаром
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // Ищет по названию без учёта регистра
    public Optional<Product> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    // Выбрасывает исключение, если товар отсутствует
    public Product getProductOrThrow(Long id) {
        return findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product with id " + id + " not found"));
    }

    // Возвращает название или "Unknown"
    public String getProductName(Long id) {
        return findById(id)
                .map(Product::getName)
                .orElse("Unknown");
    }
}
