package lesson12.task5;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Product product1 = new Product(1L, "Laptop", 1500.0);
        Product product2 = new Product(1L, "Laptop", 1500.0);

        Set<Product> products = new HashSet<>();
        products.add(product1);
        products.add(product2);

        System.out.println(products.size());
    }
}
