package lesson13.task2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Product product1 = new Product("Laptop", 1000);
        Product product2 = new Product("Phone", 500);
        Product product3 = new Product("Monitor", 500);
        Product product4 = new Product("Keyboard", 100);
        Product product5 = new Product("Mouse", 100);

        List<Product> products = new ArrayList<>();

        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);


        // 1-2. Цена по возрастанию, при равной цене - по названию
        products.sort(Comparator.comparing(Product::getPrice)
                .thenComparing(Product::getName));

        System.out.println("Сортировка по цене по возрастанию, при равной цене - по названию:");
        products.forEach(System.out::println);

        // 3. Цена по убыванию, при равной цене - название по возрастанию
        products.sort(Comparator.comparing(Product::getPrice).reversed()
                .thenComparing(Product::getName));

        System.out.println("Сортировка по цене по убыванию, при равной цене - название по возрастанию:");
        products.forEach(System.out::println);
    }
}
