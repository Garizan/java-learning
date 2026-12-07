package lesson16.task7;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class FirstUniqueChar {

    public static Optional<Character> firstUniqueChar(String text) {
        if (text == null || text.isEmpty()) {
            return Optional.empty();
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }

        for (Map.Entry<Character, Integer> e : counts.entrySet()) {
            if (e.getValue() == 1) {
                return Optional.of(e.getKey());
            }
        }
        return Optional.empty();
    }

    public static Optional<Character> firstUniqueCharTwoPass(String text) {
        if (text == null || text.isEmpty()) {
            return Optional.empty();
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            counts.merge(text.charAt(i), 1, Integer::sum);
        }

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (counts.get(c) == 1) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }
}