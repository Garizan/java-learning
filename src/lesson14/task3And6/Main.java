package lesson14.task3And6;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Интерфейс	Задача
 * Function<String, Integer>	Получить длину строки
 * Function<Integer, Integer>	Возвести число в квадрат
 * Function<String, String>	Перевести строку в верхний регистр
 * Consumer<String>	Вывести строку
 * Supplier<Integer>	Получить случайное число от 1 до 100
 * Supplier<Product>	Создать объект товара
 */
public class Main {

    public static void main(String[] args) {

//        Function<String, Integer> getLength = String::length;
//
//        Function<Integer, Integer> square = x -> x * x;
//
//        Function<String, String> toUpperCase = String::toUpperCase;
//
//        Consumer<String> printString = System.out::println;
//
//        Supplier<Integer> randomNumber = () -> (int) (Math.random() * 100) + 1;
//
//        Supplier<Product> createProduct = () -> new Product("Product", 10.0);
//
//        System.out.println("Length of 'Hello': " + getLength.apply("Hello"));
//        System.out.println("Square of 5: " + square.apply(5));
//        System.out.println("Uppercase of 'hello': " + toUpperCase.apply("hello"));
//        printString.accept("This is a string.");
//        System.out.println("Random number: " + randomNumber.get());
//        System.out.println("Created product: " + createProduct.get());

        ProductService service = new ProductService();
        service.addProduct(new Product("Laptop", 1200.0));
        service.addProduct(new Product("Phone", 800.0));
        service.addProduct(new Product("Monitor", 300.0));
        service.addProduct(new Product("Mouse", 25.0));
        service.addProduct(new Product("Old Cable", 0.0)); // price = 0, значит не в наличии

        System.out.println(service.getAvailableProducts());
        System.out.println(service.getProductsAbovePrice(500));
        System.out.println(service.getProductNames());
        System.out.println(service.getProductsSortedByPrice());
        System.out.println(service.getTop3ExpensiveProducts()); // Laptop, Phone, Monitor
        System.out.println(service.countAvailableProducts());   // 4
        System.out.println(service.searchByName("PHO"));        // Phone

    }
}
