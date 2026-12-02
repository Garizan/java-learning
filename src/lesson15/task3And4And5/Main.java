package lesson15.task3And4And5;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/**
 * Используй класс Product и таблицу из семи товаров сегодняшнего урока.
 * Реализуй группировку товаров по категориям, подсчёт количества позиций в каждой
 * категории, подсчёт общего остатка каждой категории и получение списка названий товаров для каждой категории.
 * <p>
 * Используя тот же список товаров, раздели товары на доступные и недоступные, проверь наличие товаров дороже 1000
 * , проверь, что все цены положительные, и убедись, что ни один товар не имеет отрицательного остатка.
 * Дополнительно раздели товары на две группы по цене: дороже 300 и остальные.
 * Помни, что для BigDecimal нельзя использовать оператор > напрямую.
 */
public class Main {
    public static void main(String[] args) {

        Product p1 = new Product(1L, "Laptop", new BigDecimal("1200.00"), "Electronics", 5);
        Product p2 = new Product(2L, "Phone", new BigDecimal("800.00"), "Electronics", 0);
        Product p3 = new Product(3L, "Mouse", new BigDecimal("30.00"), "Accessories", 20);
        Product p4 = new Product(4L, "Keyboard", new BigDecimal("80.00"), "Accessories", 10);
        Product p5 = new Product(5L, "Monitor", new BigDecimal("300.00"), "Electronics", 3);
        Product p6 = new Product(6L, "Chair", new BigDecimal("150.00"), "Furniture", 7);
        Product p7 = new Product(7L, "Table", new BigDecimal("250.00"), "Furniture", 0);

        List<Product> products = new ArrayList<>();
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        products.add(p6);
        products.add(p7);

        // Группировка товаров по категориям
        Map<String, List<Product>> groupedProducts = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        // Подсчёт количества позиций в каждой категории
        Map<String, Long> productCountByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));

        // Подсчёт общего остатка каждой категории
        Map<String, Integer> totalStockByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.summingInt(Product::getStock)));

        // Получение списка названий товаров для каждой категории
        Map<String, List<String>> productNamesByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.mapping(Product::getName, Collectors.toList())));

        System.out.println("Grouped Products: " + groupedProducts);
        System.out.println("Product Count by Category: " + productCountByCategory);
        System.out.println("Total Stock by Category: " + totalStockByCategory);
        System.out.println("Product Names by Category: " + productNamesByCategory);

        // Разделение товаров на доступные и недоступные
        Map<Boolean, List<Product>> availabiltyMap = products.stream()
                .collect(Collectors.groupingBy(p -> p.getStock() > 0));

        List<Product> availableProducts = availabiltyMap.get(true);
        List<Product> unavailableProducts = availabiltyMap.get(false);

        // Проверка наличия товаров дороже 1000
        boolean hasExpensiveProducts = products.stream()
                .anyMatch(product -> product.getStock() > 0);

        // Проверка, что все цены положительные
        boolean allPricesPositive = products.stream()
                .allMatch(p -> p.getPrice().compareTo(p.getPrice()) > 0);

        // Проверка, что ни один товар не имеет отрицательного остатка
        boolean NoNegativeStock = products.stream()
                .noneMatch(p -> p.getStock() > 0);

        // Разделение товаров на две группы по цене: дороже 300 и остальные
        Map<Boolean, List<Product>> priceGroups = products.stream()
                .collect(Collectors.partitioningBy(p -> p.getPrice().compareTo(new BigDecimal("300")) > 0));

        List<Product> over300 = priceGroups.get(true);
        List<Product> underOrEqual300 = priceGroups.get(false);

        System.out.println("Доступные: " + availableProducts);
        System.out.println("Недоступные: " + unavailableProducts);
        System.out.println("Есть дороже 1000: " + hasExpensiveProducts);
        System.out.println("Все цены положительные: " + allPricesPositive);
        System.out.println("Нет отрицательных остатков: " + NoNegativeStock);
        System.out.println("Дороже 300: " + over300);
        System.out.println("До 300 включительно: " + underOrEqual300);

        ProductService service = new ProductService(products);

        // findById
        System.out.println(service.findById(1L));            // Optional[Product ... Laptop ...]
        System.out.println(service.findById(99L));           // Optional.empty

        // findByName (без учёта регистра)
        System.out.println(service.findByName("laptop"));    // найдёт Laptop
        System.out.println(service.findByName("KEYBOARD"));  // найдёт Keyboard
        System.out.println(service.findByName("Tablet"));    // Optional.empty

        // getProductOrThrow
        System.out.println(service.getProductOrThrow(2L));   // Phone
        try {
            service.getProductOrThrow(99L);
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка: " + e.getMessage()); // Ошибка: Product not found, id=99
        }

        // getProductName
        System.out.println(service.getProductName(3L));      // Mouse
        System.out.println(service.getProductName(99L));     // Unknown
    }
}
