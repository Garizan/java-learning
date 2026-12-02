package lesson14.task5;

import java.util.List;

/**
 * Получи уникальные названия, оставь только строки длиной больше пяти символов, переведи их в верхний регистр и отсортируй по алфавиту.
 * Попробуй выполнить всё одной цепочкой Stream API.
 */
public class Main {

    public static void main(String[] args) {
        List<String> names = List.of(
                "Laptop",
                "Phone",
                "Mouse",
                "Monitor",
                "Keyboard",
                "Mouse"
        );

        List<String> namesResult = names.stream()
                .distinct()
                .filter(name -> name.length() > 5)
                .map(String::toUpperCase)
                .sorted()
                .toList();
        System.out.println("Result: " + namesResult);
    }
}
