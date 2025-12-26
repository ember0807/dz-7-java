import java.nio.file.*;
import java.util.*;
public class Task2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Путь к файлу: ");
        Path path = Paths.get(sc.nextLine());

        String longestLine = "";
        for (String line : Files.readAllLines(path)) {
            if (line.length() > longestLine.length()) {
                longestLine = line;
            }
        }
        System.out.println("Длина: " + longestLine.length());
        System.out.println("Строка: " + longestLine);
    }
}
