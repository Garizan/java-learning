package lesson14.task3And6;

public class Product {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" + "name=" + name + ", price=" + price + '}';
    }

    public boolean isAvailable() {
        if (price > 0) {
            return true;
        } else {
            return false;
        }
    }
}
