package lesson15.task3And4And5;

import java.math.BigDecimal;

public class Product {

    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final String category;
    private final int stock;

    public Product(Long id, String name,
                   BigDecimal price,
                   String category, int stock) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return name + " - " + price;
    }
}