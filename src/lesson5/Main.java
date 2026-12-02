package lesson5;

public class Main {
   static String[] products = {
            "Laptop",
            "Mouse",
            "Keyboard",
            "Monitor"
    };

    static double[] prices = {
            1200,
            25,
            75,
            300
    };
    public static void main(String[] args) {


//        printName();
//
//        int result = sum(12, 10);
//        System.out.println("Sum: " + result);
//
//        boolean resultEven = isEven(result);
//        System.out.println("Is even: " + resultEven);
//
//        int areaSquare = calculateArea(5);
//        System.out.println("Area of square: " + areaSquare);
//
//        int areaRectangle = calculateArea(5, 10);
//        System.out.println("Area of rectangle: " + areaRectangle);

        printCatalog();

        int index = findProduct("Mouse");
        System.out.println("Index of Mouse: " + index);

        String mostExpensiveProduct = getMostExpensiveProduct();
        System.out.println("Most expensive product: " + mostExpensiveProduct);

        double total = calculateTotal(25, 4);
        System.out.println("Total: " + total);

        double discountedTotal = applyDiscount(total, 10);
        System.out.println("Discounted total: " + discountedTotal);


    }


    public static void printName() {
        System.out.println("Hello, my name is John Doe");
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static boolean isEven(int number) {
        if (number %2 == 0) {
            return true;
        }
        return false;
    }

    public static int calculateArea(int side) {
        return side * side;
    }

    public static int calculateArea(int height, int width) {
        return height * width;
    }

    public static void printCatalog() {
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i] + " - " + prices[i]);
        }
    }

    public static int findProduct(String name) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public static String getMostExpensiveProduct() {
        for (int i =0; i < prices.length; i++) {
            if (prices[i] > prices[i+1]) {
                return products[i];
            }
        }
        return products[prices.length - 1];
    }

    public static double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    public static double applyDiscount(double total, double discount) {
        return total - (total * discount / 100);
    }


}
