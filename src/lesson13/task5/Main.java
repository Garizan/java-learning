package lesson13.task5;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Требования:
 * 1. Приоритет 1 должен обрабатываться первым.
 * 2. Создай PriorityQueue<Order>.
 * 3. Используй Comparator.
 * 4. Обработай все заказы через poll().
 * 5. Проверь, что порядок обработки соответствует приоритетам.
 */
public class Main {
    public static void main(String[] args) {

        Order order1 = new Order("Order1", 3);
        Order order2 = new Order("Order2", 1);
        Order order3 = new Order("Order3", 2);
        Order order4 = new Order("Order4", 4);
        Order order5 = new Order("Order5", 5);

        PriorityQueue<Order> orders = new PriorityQueue<>(Comparator.comparing(Order::getPriority));
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        orders.add(order4);
        orders.add(order5);

        // Обработка всех заказов через poll()
        int previous = 0;
        boolean correct = true;

        System.out.println("Порядок обработки заказов:");
        while (!orders.isEmpty()) {
            Order order = orders.poll();
            System.out.println("Обрабатывается: " + order);

            if (order.getPriority() < previous) {
                correct = false;
            }
            previous = order.getPriority();
        }

        System.out.println("Порядок обработки соответствует приоритетам: " + correct);

    }
}
