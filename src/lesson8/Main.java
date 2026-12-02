package lesson8;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
//        Dog dog = new Dog("Buddy", "Golden Retriever");
//        dog.makeSound();
//        dog.printInfo();

        Product product = new Product("Laptop", new BigDecimal(999.99), 10);
        ElectronicProduct electronicProduct = new ElectronicProduct("Smartphone", new BigDecimal(699.99), 5, 24);
        ClothingProduct clothingProduct = new ClothingProduct("T-Shirt", new BigDecimal(19.99), 20, 42, "Cotton");

        Product[] products = new Product[]{
                product,
                electronicProduct,
                clothingProduct
        };

        for (Product p : products) {
            p.printInfo();
            System.out.println();
        }


    }
}
