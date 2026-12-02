package lesson12.task6;

import java.util.*;

public class ProductService {

    private List<Product> products;
    private Map<Long, Product> productsById;

    public ProductService() {
        this.products = new ArrayList<>();
        this.productsById = new HashMap<>();
    }

    // Adding product to the list and map
    public boolean addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        if (productsById.containsKey(product.getId())) {
            throw new IllegalArgumentException("Product with id " + product.getId() + " already exists");
        }

        products.add(product);
        productsById.put(product.getId(), product);
        return true;
    }

    // Finding product by id
    public Product findById(Long id) {
        return productsById.get(id);
    }

    // Removing product by id
    public boolean removeProduct(Long id) {
        Product removed = productsById.remove(id);
        if (removed == null) {
            return false;
        }
        products.remove(removed);
        return true;
    }

    // Finding products by name
    public List<Product> findByName(String name) {
        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                result.add(product);
            }
        }
        return result;
    }

    // Getting all products
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Getting products above a certain price
    public List<Product> getProductsAbovePrice(double price) {
        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getPrice() > price) {
                result.add(product);
            }
        }
        return result;
    }

    // Getting unique product names
    public Set<String> getUniqueNames() {
        Set<String> names = new HashSet<>();

        for (Product product : products) {
            names.add(product.getName());
        }

        return names;
    }


}
