package lesson16.task7;

import static lesson16.task7.FirstUniqueChar.firstUniqueChar;
import static lesson16.task7.FirstUniqueChar.firstUniqueCharTwoPass;

public class Main {

    public static void main(String[] args) {
        String[] tests = {"swiss", "leetcode", "loveleetcode", "aabbcc", ""};
        for (String t : tests) {
            System.out.printf("\"%s\" -> %s | %s%n",
                    t, firstUniqueChar(t), firstUniqueCharTwoPass(t));
        }
    }
}
