package lesson13.task6;

public class Main {

    static int steps;
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
             steps = 0;
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(int[] arr, int target) {
        steps = 0;
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            steps++;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 7, 10, 15, 20, 25, 30, 35, 40};

        // 3. Ищем 25
        int index = linearSearch(numbers, 25);
        System.out.println("Линейный, 25: индекс " + index + ", шагов " + steps);
        index = binarySearch(numbers, 25);
        System.out.println("Бинарный, 25: индекс " + index + ", шагов " + steps);

        // 4. Ищем 100
        index = linearSearch(numbers, 100);
        System.out.println("Линейный, 100: индекс " + index + ", шагов " + steps);
        index = binarySearch(numbers, 100);
        System.out.println("Бинарный, 100: индекс " + index + ", шагов " + steps);

        // 5. Массив из 1000 отсортированных чисел: 1, 2, ..., 1000
        int[] big = new int[1000];
        for (int i = 0; i < big.length; i++) {
            big[i] = i + 1;
        }

        System.out.println("\nМассив из 1000 элементов, ищем последний (1000):");
        linearSearch(big, 1000);
        System.out.println("Линейный: шагов " + steps);
        binarySearch(big, 1000);
        System.out.println("Бинарный: шагов " + steps);

        System.out.println("\nМассив из 1000 элементов, ищем отсутствующее (1001):");
        linearSearch(big, 1001);
        System.out.println("Линейный: шагов " + steps);
        binarySearch(big, 1001);
        System.out.println("Бинарный: шагов " + steps);
    }
}
