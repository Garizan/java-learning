package lesson13.task5;

public class Order {

    private String number;
    private int priority;

    public Order(String number, int priority) {
        this.number = number;
        this.priority = priority;
    }

    public String getNumber() {
        return number;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Order{" +
                "number='" + number + '\'' +
                ", priority=" + priority +
                '}';
    }
}
