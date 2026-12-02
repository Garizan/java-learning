package lesson6;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
//        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180);
//        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 281);
//
//        book1.printInfo();
//        System.out.println();
//        book2.printInfo();

        Product product1 = new Product("Laptop", new BigDecimal("999.99"), 5);
        Product product2 = new Product("Smartphone", new BigDecimal("599.99"));
//        Product product3 = new Product("Tablet", new BigDecimal("599.99"));
//        Product product4 = new Product("Desktop", new BigDecimal("599.99"));
//        Product product5 = new Product("Tablet", new BigDecimal("599.99"));
//        Product product6 = new Product("Desktop", new BigDecimal("599.99"));
//
//        product1.printInfo();
//        System.out.println();
//        product2.printInfo();
//        System.out.println();
//        product3.printInfo();
//
//        System.out.println("\nAdding stock to the smartphone...");
        product2.addStock(10);
        product2.removeStock(1);
//
//        BigDecimal totalPrice = product1.getTotalPrice();
//        System.out.println("\nTotal price of " + product1.getName() + ": $" + totalPrice);
//
//        System.out.println("\nTotal number of products created: " + Product.productCount);
    }
}
