package lesson9.task2;

import java.math.BigDecimal;

public class ClothingProduct extends Product implements Discountable {

    private String model;
    public ClothingProduct(String name, BigDecimal price, int quantity, String model) {
        super(name, price, quantity);
        this.model = model;
    }

    @Override
    public String getCategory() {
        return "Clothing";
    }

    @Override
    public BigDecimal getDiscountedPrice(BigDecimal percent) {
        if (percent == null
                || percent.compareTo(BigDecimal.ZERO) < 0
                || percent.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Invalid discount percentage");
        }
        return getPrice().multiply(BigDecimal.ONE.subtract(percent.movePointLeft(2)));
    }
}
