package lesson15.task1;

import java.util.List;

/**
 * Используя reduce(), найди сумму всех чисел, произведение всех чисел, максимальное и минимальное число.
 * Дополнительно попробуй решить те же задачи с помощью mapToInt() там, где есть подходящие методы.
 */
public class Main {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(
                5, 10, 15, 20, 25
        );

        int summ = numbers.stream()
//                .reduce(0, Integer::sum);
                .mapToInt(Integer::intValue).sum();

        int multiplication = numbers.stream()
                .reduce(1, (a, b) -> a * b);

        int maximum = numbers.stream()
//                .reduce(Integer::max)
//                .get();
                .mapToInt(Integer::intValue).max().getAsInt();

        int minimum = numbers.stream()
//                .reduce(Integer::min)
//                .get();
        .mapToInt(Integer::intValue).min().getAsInt();

        System.out.println("Сумма всех чисел: " + summ);
        System.out.println("Произведение всех чисел: " + multiplication);
        System.out.println("Максимальное число: " + maximum);
        System.out.println("Минимальное число: " + minimum);
    }
}
