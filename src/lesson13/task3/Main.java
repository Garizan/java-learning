package lesson13.task3;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Реализуй:
 * 1. Добавление заказа.
 * 2. Получение первого заказа без удаления.
 * 3. Удаление первого заказа.
 * 4. Обработку всех заказов через while.
 * 5. Проверку пустой очереди.
 */
public class Main {

    public static void main(String[] args) {
        Queue<String> orders = new LinkedList<>();

        orders.add("Order #101");
        orders.add("Order #102");
        orders.add("Order #103");
        orders.add("Order #104");

        // Получение первого заказа без удаления
        System.out.println("Первый заказ: " + orders.peek());

        // Удаление первого заказа
        System.out.println("Удаляем первый заказ: " + orders.poll());

        // Обработка всех заказов через while
        System.out.println("Обработка всех заказов:");
        while (!orders.isEmpty()) {
            String order = orders.poll();
            System.out.println("Обрабатываем: " + order);
        }

        // Проверка пустой очереди
        if (orders.isEmpty()) {
            System.out.println("Все заказы обработаны. Очередь пуста.");
        }

        // peek() и poll() на пустой очереди возвращают null, а не бросают исключение
        System.out.println("Попытка получить первый заказ из пустой очереди: " + orders.peek());
        System.out.println("Попытка удалить первый заказ из пустой очереди: " + orders.poll());

    }
}
