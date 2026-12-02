package lesson12.task3;

import java.util.HashSet;
import java.util.Set;

/**
 * Требования:
 * 1. Выведи размер коллекции.
 * 2. Проверь наличие admin@gmail.com.
 * 3. Удали manager@gmail.com.
 * 4. Выведи оставшиеся email.
 */
public class Main {

    public static void main(String[] args) {
        Set<String> emails = new HashSet<>();

        emails.add("user@gmail.com");
        emails.add("admin@gmail.com");
        emails.add("user@gmail.com");
        emails.add("manager@gmail.com");
        emails.add("admin@gmail.com");

        System.out.println(emails.size());

        System.out.println(emails.contains("admin@gmail.com"));

        emails.remove("manager@gmail.com");

        for (String email : emails) {
            System.out.println(email);
        }

    }
}
