package lesson13.task4;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Реализуй поведение кнопки «Назад»:
 * - переход на новую страницу добавляет её в стек;
 * - нажатие «Назад» удаляет текущую страницу;
 * - программа показывает предыдущую страницу.
 */
public class Main {
    public static void main(String[] args) {
        Deque<String> pages = new ArrayDeque<>();

        pages.push("Home");
        pages.push("Products");
        pages.push("Product Details");
        pages.push("Cart");

        System.out.println("Текущая страница: " + pages.peek());

        // Нажатие кнопки "Назад"
        pages.pop();
        System.out.println("После нажатия 'Назад', текущая страница: " + pages.peek());

        pages.pop();
        System.out.println("После нажатия 'Назад', текущая страница: " + pages.peek());

        pages.pop();
        System.out.println("После нажатия 'Назад', текущая страница: " + pages.peek());

    }
}
