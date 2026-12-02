package lesson9.task2;

import java.math.BigDecimal;

public interface Discountable {
    BigDecimal getDiscountedPrice(BigDecimal percent);
}
