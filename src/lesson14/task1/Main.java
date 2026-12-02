package lesson14.task1;

public class Main {

    public static void main(String[] args) {

        MathOperation summ = (a, b) -> a + b;
        MathOperation sub = (a, b) -> a - b;
        MathOperation mult = (a, b) -> a * b;
        MathOperation div = (a, b) -> {
            if (b == 0) {
                throw new IllegalArgumentException("Division by zero is not allowed.");
            }
            return a / b;
        };

        System.out.println("Sum: " + summ.calculate(5, 3));
        System.out.println("Subtraction: " + sub.calculate(5, 3));
        System.out.println("Multiplication: " + mult.calculate(5, 3));
        System.out.println("Division: " + div.calculate(5, 3));

    }
}
