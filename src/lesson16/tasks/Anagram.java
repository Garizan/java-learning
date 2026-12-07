package lesson16.tasks;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anagram {

    public static boolean isAnagram(
            String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        Map<Character, Integer> count = new HashMap<>();

        for (char ch : first.toCharArray()) {
            count.merge(ch, 1, Integer::sum);
        }

        for (char ch : second.toCharArray()) {
            Integer c = count.get(ch);
            if (c == null || c == 0) {
                return false;
            }
            count.put(ch, c - 1);
        }
        return true;
    }
}
