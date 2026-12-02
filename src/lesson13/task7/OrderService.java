package lesson13.task7;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class OrderService {

    private Queue<Order> orders;
    private PriorityQueue<Order> urgentOrders;

    public OrderService() {
        orders = new LinkedList<>();
        // Сначала меньший приоритет; при равенстве - по id (кто создан раньше)

        urgentOrders = new PriorityQueue<>(
                Comparator.comparing(Order::getPriority)
                        .thenComparing(Order::getId)
        );
    }

    public void addOrder(Order order) {
        orders.add(order);
        System.out.println("Order added: " + order);
    }

    public void addUrgentOrder(Order order) {
        urgentOrders.add(order);
        System.out.println("Добавлен СРОЧНЫЙ заказ: #" + order.getId()
                + " (приоритет " + order.getPriority() + ")");
    }

    public boolean hasOrders() {
        return !orders.isEmpty() || !orders.isEmpty();
    }

    // 3-4. Срочные первыми, внутри срочных - по приоритету
    public Order processNext() {
        if (!urgentOrders.isEmpty()) {
            Order order = urgentOrders.poll();
            System.out.println("Processing urgent order: " + order);
            return order;
        } else if (!orders.isEmpty()) {
            Order order = orders.poll();
            System.out.println("Processing regular order: " + order);
            return order;
        } else {
            System.out.println("No orders to process.");
            return null;
        }

    }

    public void processAll() {
        while (hasOrders()) {
            processNext();
        }
        System.out.println("All orders have been processed.");
    }

}
