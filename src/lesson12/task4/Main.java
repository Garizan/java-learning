package lesson12.task4;

import java.util.HashMap;
import java.util.Map;

/**
 * Требования:
 * 1. Получи товар с ID 102.
 * 2. Замени товар с ID 103 на Monitor.
 * 3. Удали ID 104.
 * 4. Проверь наличие ID 101.
 * 5. Выведи все товары через entrySet().
 */
public class Main {
    public static void main(String[] args) {
        Map<Integer, String> products = new HashMap<>();
        products.put(101, "Laptop");
        products.put(102, "Phone");
        products.put(103, "Mouse");
        products.put(104, "Keyboard");

        System.out.println("Product with ID 102: " + products.get(102));
        products.put(103, "Monitor");
        products.remove(104);
        System.out.println("Contains ID 101: " + products.containsKey(101));

        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Product: " + entry.getValue());
        }
    }
}
