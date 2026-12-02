package lesson11.task1;

public class Main {

    public static void main(String[] args) {


        try {
            String value = "150";
            int number = Integer.parseInt(value);

            double result = 100 / number;

            System.out.println("Result: " + result);

        }catch (NumberFormatException e) {
            System.out.println("Errot: Invalid number format.");
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Execution completed.");
        }
    }
}
