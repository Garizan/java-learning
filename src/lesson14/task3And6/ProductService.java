package lesson14.task3And6;
/**
 * Необходимые методы:
 * Метод	Назначение
 * addProduct(Product product)	Добавить товар
 * getAvailableProducts()	Получить товары в наличии
 * getProductsAbovePrice(double price)	Получить товары дороже указанной цены
 * getProductNames()	Получить список названий
 * getProductsSortedByPrice()	Отсортировать товары по цене
 * getTop3ExpensiveProducts()	Получить три самых дорогих товара
 * countAvailableProducts()	Посчитать товары в наличии
 * searchByName(String name)	Поиск по части названия без учёта регистра
 */
import java.util.*;

public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(Objects.requireNonNull(product, "Product cannot be null"));
    }

    public List<Product> getAvailableProducts() {
        return products.stream()
                .filter(Product::isAvailable)
                .toList();
    }

    public List<Product> getProductsAbovePrice(double price) {
        return products.stream()
                .filter(product -> product.getPrice() > price)
                .toList();
    }

    public List<String> getProductNames() {
        return products.stream()
                .map(Product::getName)
                .toList();
    }

    public List<Product> getProductsSortedByPrice() {
        return products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toList();
    }

    public List<Product> getTop3ExpensiveProducts() {
        return products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .limit(3)
                .toList();
    }

    public long countAvailableProducts() {
        return products.stream()
                .filter(Product::isAvailable)
                .count();
    }

    public List<String> searchByName(String name) {
        String lowerCaseName = name.toLowerCase(Locale.ROOT);
        return products.stream()
                .map(Product::getName)
                .filter(p -> p.toLowerCase(Locale.ROOT).contains(lowerCaseName))
                .toList();
    }



}
