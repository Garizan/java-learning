package lesson14.task2;

import java.util.function.Predicate;

/**
 * Создай четыре объекта Predicate<Integer> для проверки следующих условий:
 * - Число положительное.
 * - Число чётное.
 * - Число больше 100.
 * - Число одновременно положительное и чётное.
 */
public class Main {

    public static void main(String[] args) {
        Predicate<Integer> number = n -> n > 0;
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> greaterThan100 = n -> n > 100;
        Predicate<Integer> positeveAndEven = number.and(even);

        System.out.println("Is 50 positive? " + number.test(50));
        System.out.println("Is 50 even? " + even.test(50));
        System.out.println("Is 50 greater than 100? " + greaterThan100.test(50));
        System.out.println("Is 50 positive and even? " + positeveAndEven.test(50));
    }
}
