package lesson6;

import java.math.BigDecimal;

public class Product {

     static int productCount = 0;

    private String name;
    private BigDecimal price;
    private int quantity;

    public Product(String name, BigDecimal price, int quantity) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be less than 0");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be less than 0");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        productCount++;
    }

    public Product(String name, BigDecimal price) {
        this(name, price,0);
    }

    public BigDecimal getTotalPrice() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    public void addStock(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to add cannot be less than 0");
        }
        quantity += amount;
    }

    public void removeStock(int amount) {

        if (amount <= 0 || amount > quantity) {
            throw new IllegalArgumentException(
                    "Недопустимое количество для списания"
            );
        }

        quantity -= amount;
    }

    public void printInfo() {
        System.out.println("Product: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: $" + getTotalPrice());
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be less than 0");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be less than 0");
        }
        this.quantity = quantity;
    }


}
