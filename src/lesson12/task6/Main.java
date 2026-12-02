package lesson12.task6;

/**
 * Реализуй методы:
 * Метод	Что делает
 * addProduct(Product product)	Добавляет товар
 * findById(Long id)	Находит товар по ID
 * removeProduct(Long id)	Удаляет товар
 * findByName(String name)	Ищет товар по названию
 * getAllProducts()	Возвращает все товары
 * getProductsAbovePrice(double price)	Возвращает товары дороже указанной цены
 * getUniqueNames()	Возвращает уникальные названия товаров.
 * Дополнительное требование: используй HashSet для получения уникальных названий и ArrayList для хранения каталога.
 * Подумай, как поддерживать products и productsById согласованными при добавлении и удалении товаров.
 */

public class Main {

    public static void main(String[] args) {

        ProductService service = new ProductService();

        service.addProduct(new Product(1L, "Laptop", 1500, 5));
        service.addProduct(new Product(2L, "Phone", 800, 10));
        service.addProduct(new Product(3L, "Mouse", 25.5, 50));
        service.addProduct(new Product(4L, "Phone", 950, 3));

     //   System.out.println("Дубликат ID: " + service.addProduct(new Product(1L, "Tablet", 300, 2)));
        System.out.println("Найден по ID 2: " + service.findById(2L));
        System.out.println("Phone: " + service.findByName("phone"));
        System.out.println("Дороже 500: " + service.getProductsAbovePrice(500));

        service.removeProduct(3L);
        System.out.println("После удаления: " + service.getAllProducts());
        System.out.println("Уникальные названия: " + service.getUniqueNames());
    }
}
