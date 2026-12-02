package lesson1;

public class Main {
    public static void main(String[] args) {
        TimeInterval interval1 = new TimeInterval(3661);
        String result1 = interval1.toString();
        System.out.println(result1);

        TimeInterval interval2 = new TimeInterval(2, 32,12);
        String result2 = interval2.toString();
        int totalSeconds = interval2.totalSeconds();
        System.out.println(result2);
        System.out.println("Total seconds: " + totalSeconds);
    }
}
