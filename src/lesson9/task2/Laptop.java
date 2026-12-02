package lesson9.task2;

import java.math.BigDecimal;

public class Laptop implements Returnable, Shippable {

    private String model;
    private BigDecimal price;
    private boolean returnable;

    public Laptop(String model, BigDecimal price, boolean returnable) {
        this.model = model;
        this.price = price;
        this.returnable = returnable;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean canReturn() {
        return returnable;
    }


}
