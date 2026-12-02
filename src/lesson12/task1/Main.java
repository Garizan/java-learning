package lesson12.task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Требования:
 * 1. Добавь пять товаров.
 * 2. Выведи все товары через for-each.
 * 3. Выведи товар с индексом 2.
 * 4. Замени один товар через set().
 * 5. Удали один товар.
 * 6. Проверь наличие "Laptop" через contains().
 * 7. Выведи количество товаров.
 */

public class Main {
    public static void main(String[] args) {
        List<String> products = new ArrayList<>();

        products.add("Laptop");
        products.add("Smartphone");
        products.add("Tablet");
        products.add("Headphones");
        products.add("Smartwatch");

        for(String product : products) {
            System.out.println(product);
        }

        System.out.println(products.get(2));

        products.set(1, "Camera");
        products.remove(3);
        System.out.println(products.contains("Camera"));

        System.out.println(products.size());
    }
}
