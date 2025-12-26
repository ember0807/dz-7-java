import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========== ГЛАВНОЕ МЕНЮ ==========");
            System.out.println("1. Задание 1: Лямбды (Даты)");
            System.out.println("2. Задание 2: Лямбды (Дроби)");
            System.out.println("3. Задание 3: Лямбды (Макс/Мин из 4-х)");
            System.out.println("4. Задание 4: Сумма в массиве по условию");
            System.out.println("5. Задание 5: ИС 'Корпорация' (Работа с файлами)");
            System.out.println("0. Выход");
            System.out.print("\nВыберите номер задания: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> Task1.main(new String[0]);
                case "2" -> Task2.main(new String[0]);
                case "3" -> Task3.main(new String[0]);
                case "4" -> Task4.main(new String[0]);
                case "5" -> Corporation.main(new String[0]);
                case "0" -> {
                    System.out.println("Программа завершена.");
                    return;
                }
                default -> System.out.println("Ошибка: выберите число от 0 до 5.");
            }

            System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
            sc.nextLine();
        }
    }
}
