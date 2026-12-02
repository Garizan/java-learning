package less1;

public class Main {

    public static void main(String[] args) {
//        String name = "Asus";
//        double price = 12.2;
//        int quantity = 23;
//        boolean accessibility = false;
//        int category = 1;
//
//        System.out.println("Name: " + name);
//        System.out.println("Price: " + price);
//        System.out.println("Quantity: " + quantity);
//        System.out.println("Accessibility: " + accessibility);
//        System.out.println("Category: " + category);
//
//        double totalPrice = price * quantity;
//        System.out.println("Total Price: " + totalPrice);

//        String productName = "Asus";
//        double price = 500.5;
//        int quantity = 12;
//        double balance = 10000.0;
//        boolean isAvailable = true;
//        boolean isRegistered = true;
//
//
//        if (isRegistered && quantity > 0) {
//
//            if (isAvailable && balance >= price) {
//                if (price > 500 && price <= 1000) {
//                    price = price * 0.9; // Apply 10% discount
//                    System.out.println("Успешная покупка: " + productName + " со скидкой 10% за " + price);
//                } else {
//                    System.out.println("Успешная покупка: " + productName);
//                }
//            }
//            else {
//                System.out.println("Покупка не удалась: недостаточно средств или товар недоступен");
//            }
//        }
//        else {
//            System.out.println("Покупка не удалась: пользователь не зарегистрирован или товар недоступен");
//        }
//
//        String role = "user";
//        switch (role) {
//            case "admin":
//                System.out.println("Вы вошли как администратор");
//                break;
//            case "moderator":
//                System.out.println("Вы вошли как модератор");
//                break;
//            case "user":
//                System.out.println("Вы вошли как пользователь");
//                break;
//            default:
//                System.out.println("Неизвестная роль");
//        }
//
//        int[] numbers = {10, 20, 30, 40};
//
//        int sum = 0;
//        int max = numbers[0];
//
//        for (int i = 0; i < numbers.length; i++) {
//            sum += numbers[i];
//        }
//
//        for (int i = 0; i < numbers.length; i++){
//            if (numbers[i] > max) {
//                max = numbers[i];
//            }
//        }
//        System.out.println("Max: " + max);
//        System.out.println(sum);
//
//
//        String[] products = {"Apple", "Banana", "Orange", "Grapes"};
//
//        String search = "Banana";
//        boolean found = false;
//
//        for (int i = 0; i < products.length; i++) {
//            if (products[i].equals(search)) {
//                found = true;
//                break;
//            }
//        }
//        System.out.println("Товар " + search + (found ? " найден" : " не найден"));

//
//        /**
//         * Напиши программу, которая:
//         * 1. Выводит числа от 1 до 20.
//         * 2. Выводит только чётные числа от 1 до 20.
//         * 3. Считает сумму чисел от 1 до 100.
//         */
//
//        for (int i = 1; i <= 20; i++) {
//            System.out.println(i);
//        }
//
//        for (int i = 1; i <= 20; i++) {
//            if (i % 2 == 0) {
//                System.out.println(i);
//            }
//        }
//
//        int sum = 0;
//        for (int i = 1; i <= 100; i++) {
//            sum += i;
//        }
//
//        System.out.println("Сумма чисел от 1 до 100: " + sum);
//
//
//        /**
//         * Создай три цикла:
//         * - for — вывести числа от 1 до 5.
//         * - while — вывести числа от 5 до 1.
//         * - do-while — вывести текст Hello Java три раза.
//         */
//
//
//        for (int i = 1; i <= 5; i++) {
//            System.out.println(i);
//        }
//
//        int m = 5;
//        while (m >= 1) {
//            System.out.println(m);
//            m--;
//        }
//
//        int j = 0;
//        do {
//            System.out.println("Hello Java");
//            j++;
//        } while (j < 3);
//
//
//        /**
//         * Максимальное число.
//         * Минимальное число.
//         *Сумму всех элементов.
//         * Среднее арифметическое.
//         * Количество чётных чисел
//         */
//
//        int[] numbers = {12, 5, 27, 8, 19, 3, 40};
//
//        int max = numbers[0];
//        int min = numbers[0];
//        int summa = 0;
//        int evenCount = 0;
//        double average = 0.0;
//
//        for (int i = 0; i < numbers.length; i++) {
//            if (max < numbers[i]) {
//                max = numbers[i];
//            }
//        }
//        for (int i = 0; i < numbers.length; i++) {
//            if (min > numbers[i]) {
//                min = numbers[i];
//            }
//        }
//        for (int i = 0; i < numbers.length; i++) {
//            summa += numbers[i];
//        }
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] % 2 ==0) {
//                evenCount++;
//            }
//        }
//        for (int i = 0; i < numbers.length; i++) {
//            average = summa / numbers.length;
//        }
//
//        System.out.println("Максимальное число: " + max);
//        System.out.println("Минимальное число: " + min);
//        System.out.println("Сумма всех элементов: " + summa);
//        System.out.println("Среднее арифметическое: " + average);
//        System.out.println("Количество чётных чисел: " + evenCount);
//

        /**
         * Вывод всех товаров с ценами.
         * Поиск товара по названию.
         * Вывод товаров, цена которых больше 100.
         * Поиск самого дорогого товара.
         * Подсчёт общей стоимости всех товаров в каталоге.
         */
//
//        String[] products = {
//                "Laptop",
//                "Phone",
//                "Mouse",
//                "Keyboard",
//                "Monitor"
//        };
//
//        double[] prices = {
//                1000.0,
//                700.0,
//                25.0,
//                50.0,
//                300.0
//        };
//
//        for (int i = 0; i < products.length; i++) {
//            for (int j = 0; j < prices.length; j++) {
//                if (i == j) {
//                    System.out.println(products[i] + " - " + prices[j]);
//                }
//            }
//        }
//        String name = "Mouse";
//        boolean found = false;
//        for (int i = 0; i < products.length; i++) {
//            if (products[i].equals(name)) {
//                found = true;
//                break;
//            }
//        }
//        System.out.println("Товар " + name + (found ? " найден" : " не найден"));
//
//        for (int i = 0; i < products.length; i++) {
//            for (int j = 0; j < prices.length; j++) {
//                if (i == j && prices[j] > 100) {
//                    System.out.println(products[i] + " - " + prices[j]);
//                }
//            }
//        }
//        double maxPrice = prices[0];
//        for (int i = 0; i < products.length; i++) {
//            for (int j = 0; j < prices.length; j++) {
//                if (i == j) {
//                    if (prices[j] > maxPrice) {
//                        maxPrice = prices[j];
//                    }
//                }
//            }
//        }
//        System.out.println("Самый дорогой товар: " + maxPrice);
//
//        double averagePrice = 0.0;
//        for (int i = 0; i < products.length; i++) {
//            for (int j = 0; j < prices.length; j++) {
//                if (i == j) {
//                    averagePrice += prices[j];
//                }
//            }
//        }
//        System.out.println("Общая стоимость всех товаров: " + averagePrice);
//

        int[] numbers = {4, 8, 2, 8, 10, 3, 10};

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > max) {
                secondMax = max;
                max = numbers[i];
            } else if (numbers[i] > secondMax && numbers[i] != max) {
                secondMax = numbers[i];
            }

        }

        System.out.println("Второе максимальное число: " + secondMax);
    }


}
