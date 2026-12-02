package lesson13.task1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/**
 * Выполни:
 * 1. Сортировку по цене от меньшей к большей.
 * 2. Сортировку по цене от большей к меньшей.
 * 3. Сортировку по названию.
 * 4. Сортировку по ID.
 * Используй Comparator.comparing().
 */
public class Main {

    public static void main(String[] args) {

        Product product1 = new Product(1L, "Laptop", 1500);
        Product product2 = new Product(2L, "Mouse", 30);
        Product product3 = new Product(3L, "Keyboard", 80);
        Product product4 = new Product(4L, "Monitor", 300);
        Product product5 = new Product(5L, "Phone", 800);

        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);

        // Сортировка по цене от меньшей к большей
        products.sort(Comparator.comparing(Product::getPrice));
        System.out.println("Сортировка по цене от меньшей к большей: ");
        products.forEach(System.out::println);

        // Сортировка по цене от большей к меньшей
        products.sort(Comparator.comparing(Product::getPrice).reversed());
        System.out.println("Сортировка по цене от большей к меньшей: ");
        products.forEach(System.out::println);

        // Сортировка по названию
        products.sort(Comparator.comparing(Product::getName));
        System.out.println("Сортировка по названию: ");
        products.forEach(System.out::println);

        // Сортировка по ID
        products.sort(Comparator.comparing(Product::getId));
        System.out.println("Сортировка по ID: ");
        products.forEach(System.out::println);
    }

}
