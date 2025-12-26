import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Corporation {
    private static List<Employee> employees = new ArrayList<>();
    private static final String FILE_NAME = "employees.dat";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile(); // Авто-загрузка при старте

        while (true) {
            System.out.println("\n--- КОРПОРАЦИЯ ---");
            System.out.println("1. Добавить сотрудника");
            System.out.println("2. Редактировать");
            System.out.println("3. Удалить");
            System.out.println("4. Поиск по фамилии");
            System.out.println("5. Вывод по возрасту / букве");
            System.out.println("6. Сохранить сейчас");
            System.out.println("7.  Вывести всех сотрудников");
            System.out.println("0. Выход");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> editEmployee();
                case 3 -> deleteEmployee();
                case 4 -> searchByLastName();
                case 5 -> filterOutput();
                case 6 -> saveToFile();
                case 7 -> showAllEmployees();
                case 0 -> {
                    saveToFile(); // Авто-сохранение при выходе
                    System.exit(0);
                }
            }
        }
    }

    private static void searchByLastName() {
        System.out.print("Введите фамилию: ");
        String name = scanner.nextLine();
        employees.stream()
                .filter(e -> e.getLastName().equalsIgnoreCase(name))
                .forEach(System.out::println);
    }
    private static void showAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("Список сотрудников пуст.");
        } else {
            System.out.println("\n--- СПИСОК ВСЕХ СОТРУДНИКОВ ---");
            for (int i = 0; i < employees.size(); i++) {
                System.out.println((i + 1) + ". " + employees.get(i));
            }
            System.out.println("-------------------------------");
        }
    }
    private static void filterOutput() {
        System.out.println("1. По возрасту\n2. По первой букве");
        int type = Integer.parseInt(scanner.nextLine());
        List<Employee> result = new ArrayList<>();

        if (type == 1) {
            System.out.print("Возраст: ");
            int age = Integer.parseInt(scanner.nextLine());
            result = employees.stream().filter(e -> e.getAge() == age).collect(Collectors.toList());
        } else {
            System.out.print("Буква: ");
            String letter = scanner.nextLine().toLowerCase();
            result = employees.stream().filter(e -> e.getLastName().toLowerCase().startsWith(letter)).collect(Collectors.toList());
        }

        result.forEach(System.out::println);
        System.out.print("Сохранить результат в файл? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            saveListToFile(result, "search_result.txt");
        }
    }
    private static void addEmployee() {
        System.out.print("Фамилия: ");
        String name = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = Integer.parseInt(scanner.nextLine());
        employees.add(new Employee(name, age));
    }
    // Сохранение всей базы (Сериализация)
    private static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
            System.out.println("Данные успешно сохранены.");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    // Загрузка всей базы
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                employees = (List<Employee>) ois.readObject();
            } catch (Exception e) {
                System.out.println("Ошибка загрузки: " + e.getMessage());
            }
        }
    }

    // Сохранение конкретного списка (Текстовый формат)
    private static void saveListToFile(List<Employee> list, String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Employee e : list) pw.println(e);
            System.out.println("Результаты записаны в " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка записи.");
        }
    }

    // Метод удаления и редактирования реализуются по индексу или поиску фамилии
    private static void deleteEmployee() {
        System.out.print("Введите фамилию для удаления: ");
        String name = scanner.nextLine();
        employees.removeIf(e -> e.getLastName().equalsIgnoreCase(name));
    }

    private static void editEmployee() {
        System.out.print("Кого редактируем (фамилия): ");
        String name = scanner.nextLine();
        for (Employee e : employees) {
            if (e.getLastName().equalsIgnoreCase(name)) {
                System.out.print("Новая фамилия: ");
                e.setLastName(scanner.nextLine());
                System.out.print("Новый возраст: ");
                e.setAge(Integer.parseInt(scanner.nextLine()));
                break;
            }
        }
    }
}
