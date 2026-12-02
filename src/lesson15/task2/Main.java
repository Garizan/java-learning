package lesson15.task2;

import java.util.List;

/**
 * Получи один общий список, оставь только чётные числа, умножь каждое на 10 и собери результат.
 * Выполни всё одной цепочкой Stream API.
 */
public class Main {

    public static void main(String[] args) {
        List<List<Integer>> numbers = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9)
        );

        List<Integer> result = numbers.stream()
                .flatMap(List::stream)
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10)
                .toList();

        System.out.println(result);
    }


}
