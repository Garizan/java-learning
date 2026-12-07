package lesson16.tasks;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {

        Set<Integer> seen = new HashSet<>();

        for (int number : nums) {

            if(!seen.add(number)) {
                return true;
            }
        }
        return false;
    }
}
