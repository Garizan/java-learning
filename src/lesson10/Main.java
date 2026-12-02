package lesson10;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
//        Student student1 = new Student(1,"Alex", "alex@mail.ru");
//        Student student2 = new Student(2,"Bob", "alex@mail.ru");
//
//        Set<Student> students = new HashSet<>();
//        students.add(student1);
//        students.add(student2);
//
//        for (Student student : students) {
//            System.out.println(student);
//        }

        Product product1 = new Product("SKU1", "Product 1", new BigDecimal(10.0));
        Product product2 = new Product("SKU1", "Product 2", new BigDecimal(20.0));
        Product product3 = new Product("SKU2", "Product 3", new BigDecimal(30.0));

        Set<Product> products = new HashSet<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);

        for (Product product : products) {
            System.out.println(product);
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 100; i++) {
            sb.append(i);

            if (i < 99) {
                sb.append(", ");
            }
        }

        String result = sb.toString();
        System.out.println(result);
    }
}
