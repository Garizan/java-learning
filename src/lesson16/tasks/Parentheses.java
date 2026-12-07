package lesson16.tasks;

import java.util.ArrayDeque;
import java.util.Deque;

public class Parentheses {

    public static boolean validParentheses(String str) {

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : str.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') {

                stack.push(c);

            } else {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((c == ')' && top == '(') ||
                        (c == ']' && top == '[') ||
                        (c == '}' && top == '{')) {

                    continue;
                }

                return false;
            }
        }

        return stack.isEmpty();
    }
}
