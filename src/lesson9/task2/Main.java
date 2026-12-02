package lesson9.task2;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        ElectronicProduct phone = new ElectronicProduct(
                "Phone", new BigDecimal("1000.00"), 2, "X100");
        ClothingProduct shirt = new ClothingProduct(
                "T-shirt", new BigDecimal("50.00"), 5, "M");

        BigDecimal[] percents = {
                new BigDecimal("10"),
                new BigDecimal("25"),
                new BigDecimal("100"),
                new BigDecimal("-10"),
                new BigDecimal("150")
        };

        Discountable[] products = {phone, shirt};

        for (Discountable product : products) {
            Product p = (Product) product;
            System.out.println("=== " + p.getName() + " (" + p.getCategory()
                    + "), цена: " + p.getPrice() + " ===");

            for (BigDecimal percent : percents) {
                try {
                    BigDecimal result = product.getDiscountedPrice(percent);
                    System.out.println("Скидка " + percent + "% -> " + result);
                } catch (IllegalArgumentException e) {
                    System.out.println("Скидка " + percent + "% -> ОШИБКА: " + e.getMessage());
                }
            }
            System.out.println();
        }
    }
}
