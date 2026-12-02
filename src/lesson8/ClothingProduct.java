package lesson8;

import java.math.BigDecimal;

public class ClothingProduct extends Product{

    private int size;
    private String material;

    public ClothingProduct(String name, BigDecimal price, int quantity, int size, String material) {
        super(name, price, quantity);
        if (size == 0) {
            throw new IllegalArgumentException("Size must be greater than 0");
        }
        if (material == null || material.isEmpty()) {
            throw new IllegalArgumentException("Material cannot be null or empty");
        }
        this.size = size;
        this.material = material;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Size: " + size);
        System.out.println("Material: " + material);
    }

}
