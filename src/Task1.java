import java.nio.file.*;
import java.util.*;

public class Task1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите путь к первому файлу:");
        Path path1 = Paths.get(sc.nextLine());
        System.out.println("Введите путь ко второму файлу:");
        Path path2 = Paths.get(sc.nextLine());

        List<String> lines1 = Files.readAllLines(path1);
        List<String> lines2 = Files.readAllLines(path2);

        int maxLines = Math.max(lines1.size(), lines2.size());
        for (int i = 0; i < maxLines; i++) {
            String s1 = i < lines1.size() ? lines1.get(i) : "[Файл закончился]";
            String s2 = i < lines2.size() ? lines2.get(i) : "[Файл закончился]";

            if (!s1.equals(s2)) {
                System.out.println("Несовпадение в строке " + (i + 1) + ":");
                System.out.println("Файл 1: " + s1);
                System.out.println("Файл 2: " + s2);
            }
        }
    }
}
