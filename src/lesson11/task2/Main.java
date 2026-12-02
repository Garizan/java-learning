package lesson11.task2;

public class Main {
    public static void main(String[] args) {
//        Storage<Integer> integerStorage = new Storage<>();
//        integerStorage.setValue(32);
//        System.out.println("Integer value: " + integerStorage.getValue());
//
//        Storage<String> stringStorage = new Storage<>();
//        stringStorage.setValue("hello");
//        System.out.println("String value: " + stringStorage.getValue());
//
//        Storage<BankAccount> bankAccountStorage = new Storage<>();
//        BankAccount account = new BankAccount(1000);
//        bankAccountStorage.setValue(account);
//        System.out.println("Bank account balance: " + bankAccountStorage.getValue().getBalance());

        // 1. Создаём тестовые массивы ссылочных типов
        String[] words = {"Java", "Generics", "Код"};
        Integer[] numbers = {10, 20, 30, 40};
        Double[] prices = {19.99, 5.50, 100.0};

        // 2. Вызываем generic-метод для каждого массива
        System.out.print("Массив строк: ");
        printArray(words);

        System.out.print("Массив целых чисел: ");
        printArray(numbers);

        System.out.print("Массив дробных чисел: ");
        printArray(prices);


    }
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
