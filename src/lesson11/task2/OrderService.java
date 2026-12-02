package lesson11.task2;

public class OrderService {

    public static String getOrderStatus(OrderStatus orderStatus) {
        if (orderStatus == null) {
            throw new IllegalArgumentException("Order status cannot be null");
        }
        return switch (orderStatus) {

            case NEW -> "Order is new";
            case PAID -> "Order has been paid";
            case SHIPPED -> "Order has been shipped";
            case DELIVERED -> "Order has been delivered";
            case CANCELED -> "Order has been canceled";
        };
    }
}
