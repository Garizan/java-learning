package lesson13.task7;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Product laptop = new Product(1L, "Laptop", 1200);
        Product mouse = new Product(2L, "Mouse", 30);
        Product keyboard = new Product(3L, "Keyboard", 80);
        Product monitor = new Product(4L, "Monitor", 300);
        Product phone = new Product(5L, "Phone", 800);

        OrderService service = new OrderService();

        // Обычные заказы
        service.addOrder(new Order(101L, List.of(mouse, keyboard)));
        service.addOrder(new Order(102L, List.of(laptop)));
        service.addOrder(new Order(103L, List.of(phone, mouse)));

        // Срочные заказы
        service.addUrgentOrder(new Order(201L, List.of(monitor), 2));
        service.addUrgentOrder(new Order(202L, List.of(laptop, mouse), 1));
        service.addUrgentOrder(new Order(203L, List.of(keyboard), 2));

        System.out.println("\n--- Обрабатываем один заказ ---");
        service.processNext();

        // Пока идёт работа, приходит новый срочный заказ
        System.out.println();
        service.addUrgentOrder(new Order(204L, List.of(phone), 1));

        System.out.println("\n--- Обрабатываем остальные ---");
        service.processAll();
    }
}
