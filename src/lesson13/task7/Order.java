package lesson13.task7;

import java.util.List;

public class Order {

    private final Long id;
    private final List<Product> products;
    private final int priority;

    public Order(Long id, List<Product> products) {
        this(id, products, 0);
    }

    public Order(Long id, List<Product> products, int priority) {
        this.id = id;
        this.products = products;
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    public double getTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
        public String toString() {
        return "Order{" +
                "id=" + id +
                ", products=" + products +
                ", quantity=" + priority +
                '}';
        }


}
