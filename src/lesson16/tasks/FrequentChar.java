package lesson16.tasks;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class FrequentChar {

    public static Optional<Character> mostFrequentChar(
            String text) {
        Map<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {

            frequencyMap.put(
                    ch,
                    frequencyMap.getOrDefault(ch, 0) + 1
            );
        }

        return frequencyMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }
}
