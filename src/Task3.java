import java.nio.file.*;
import java.util.*;
public class Task3 {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Paths.get("data.txt"));
        List<int[]> allArrays = new ArrayList<>();

        int totalSum = 0;
        int globalMax = Integer.MIN_VALUE;
        int globalMin = Integer.MAX_VALUE;

        for (String line : lines) {
            String[] parts = line.trim().split("\\s+");
            int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
            allArrays.add(arr);

            int sum = Arrays.stream(arr).sum();
            int max = Arrays.stream(arr).max().getAsInt();
            int min = Arrays.stream(arr).min().getAsInt();

            System.out.printf("Массив: %s | Сумма: %d, Макс: %d, Мин: %d\n", Arrays.toString(arr), sum, max, min);

            totalSum += sum;
            globalMax = Math.max(globalMax, max);
            globalMin = Math.min(globalMin, min);
        }

        System.out.println("\nИтого: Общая сумма: " + totalSum + ", Глобальный макс: " + globalMax + ", Глобальный мин: " + globalMin);
    }
}
