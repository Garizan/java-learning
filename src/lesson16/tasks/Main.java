package lesson16.tasks;

import static lesson16.tasks.Anagram.isAnagram;
import static lesson16.tasks.ContainsDuplicate.containsDuplicate;
import static lesson16.tasks.FrequentChar.mostFrequentChar;
import static lesson16.tasks.Palindrome.isPalindrome;
import static lesson16.tasks.Parentheses.validParentheses;
import static lesson16.tasks.TwoSum.twoSum;

/**
 * Задание 1. Two Sum
 * Реализуй метод:
 * public static int[] twoSum(int[] nums, int target)
 *
 * Задание 2. Найти все дубликаты
 * Реализуй метод:
 * public static Set<Integer> findDuplicates(int[] nums)
 * Входные данные: int[] nums = {1, 2, 3, 2, 4, 5, 1, 3, 3};
 *
 * Задание 3. Самый частый символ
 * Реализуй метод:
 * public static Optional<Character> mostFrequentChar(
 *         String text)
 *
 * Задание 4. Проверка анаграмм через HashMap
 * Реализуй:
 * public static boolean isAnagram(
 *         String first, String second)
 *
 * Задание 5. Улучшенный палиндром
 * Реализуй:
 * public static boolean isPalindrome(String text)
 *
 * Задание 6. Проверка скобок через Map
 * Реши задачу Valid Parentheses, но вместо длинного условия используй карту соответствий:
 * Map<Character, Character> brackets = Map.of(
 *     ')', '(',
 *     ']', '[',
 *     '}', '{'
 * );
 *
 * Задание 7. Первый уникальный символ
 * Реализуй:
 * public static Optional<Character> firstUniqueChar(
 *         String text)
 */
public class Main {

    public static void main(String[] args) {

        // Задание 1. Two Sum
        int[] nums = {2, 7, 11, 7, 15};
        int target = 9;

        int[] result = twoSum(nums, target);
        if (result.length == 2) {
            System.out.println("Indices: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No solution found.");
        }

        // Задание 2. Найти все дубликаты

        boolean result2 = containsDuplicate(nums);
        System.out.println("В этом списке есть дубликаты " + result2);

        // Задание 3. Самый частый символ

        System.out.println(mostFrequentChar("aabbbc"));      // Optional[b]
        System.out.println(mostFrequentChar("hello world")); // Optional[l]
        System.out.println(mostFrequentChar(""));

        // Задание 4. Проверка анаграмм через HashMap
        System.out.println(isAnagram("listen", "silent"));  // true
        System.out.println(isAnagram("hello", "world"));    // false
        System.out.println(isAnagram("abc", "ab"));         // false (разная длина)
        System.out.println(isAnagram("", ""));              // true

        // Задание 5. Улучшенный палиндром
        System.out.println(isPalindrome("level"));

        // Задание 6. Проверка скобок через Map
        System.out.println(validParentheses("()"));
    }

}
