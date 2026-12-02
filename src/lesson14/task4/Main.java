package lesson14.task4;

import java.util.Comparator;
import java.util.List;

/**
 * Используя Stream API, выполни следующие операции отдельно:
 * 1. Получи все чётные числа.
 * 2. Получи числа больше 10.
 * 3. Удали дубликаты.
 * 4. Возведи каждое число в квадрат.
 * 5. Отсортируй числа по убыванию.
 * 6. Получи три самых больших уникальных числа.
 * 7. Посчитай количество чисел больше 10.
 */
public class Main {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(
                5, 12, 3, 8, 12, 20, 7, 30, 8, 15
        );

        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Even numbers: " + evenNumbers);

        List<Integer> numbersGreaterThan10 = numbers.stream()
                .filter(n -> n > 10)
                .toList();
        System.out.println("Numbers greater than 10: " + numbersGreaterThan10);

        List<Integer> uniqueNumbers = numbers.stream()
                .distinct()
                .toList();
        System.out.println("Unique numbers: " + uniqueNumbers);

        List<Integer> squaredNumbers = numbers.stream()
                .map(n -> n * n)
                .toList();
        System.out.println("Squared numbers: " + squaredNumbers);

        List<Integer> filteredNumbers = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Numbers sorted in descending order: " + filteredNumbers);

        List<Integer> topThreeUniqueNumbers = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
        System.out.println("Top three unique numbers: " + topThreeUniqueNumbers);

        long countGreaterThan10 = numbers.stream()
                .filter(n -> n > 10)
                .count();
        System.out.println("Count of numbers greater than 10: " + countGreaterThan10);
    }
}
