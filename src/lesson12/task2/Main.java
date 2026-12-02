package lesson12.task2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Найди:
 * 1. Минимальную цену.
 * 2. Максимальную цену.
 * 3. Среднюю цену.
 * 4. Количество товаров дороже 200.
 * 5. Отсортированный список.
 */

public class Main {

    public static void main(String[] args) {
        List<Integer> prices = new ArrayList<>();
        prices.add(120);
        prices.add(450);
        prices.add(90);
        prices.add(700);
        prices.add(300);
        prices.add(150);

        int minPrice = Collections.min(prices);
        int maxPrice = Collections.max(prices);

        int sum = 0;
        for (int price : prices) {
            sum += price;
        }

        double averagePrice = (double) sum / prices.size();

        int countAbove200 = 0;
        for (int price : prices) {
            if (price > 200) {
                countAbove200++;
            }
        }

        System.out.println("Минимальная цена: " + minPrice);
        System.out.println("Максимальная цена: " + maxPrice);
        System.out.println("Средняя цена: " + averagePrice);
        System.out.println("Количество товаров дороже 200: " + countAbove200);

        Collections.sort(prices);

        for (int price : prices) {
            System.out.print(price + " ");
        }


    }
}
