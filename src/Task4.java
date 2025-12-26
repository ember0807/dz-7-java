import java.util.function.IntPredicate;

public class Task4 {
    public static void main(String[] args) {
        // Если здесь нет этого текста, вы ничего не увидите в консоли
        System.out.println("--- Запуск Задания 4 (Сумма в массиве) ---");

        int[] numbers = {1, -2, 3, 4, -5, 10, 20};

        // Логика подсчета
        int sumPos = sumWithCondition(numbers, x -> x > 0);
        int sumNeg = sumWithCondition(numbers, x -> x < 0);
        int sumEquals = sumWithCondition(numbers, x -> x == 10);

        // ОБЯЗАТЕЛЬНО: Вывод результатов
        System.out.println("Сумма положительных: " + sumPos);
        System.out.println("Сумма отрицательных: " + sumNeg);
        System.out.println("Равно 10: " + sumEquals);
    }

    public static int sumWithCondition(int[] arr, IntPredicate condition) {
        int sum = 0;
        for (int num : arr) {
            if (condition.test(num)) {
                sum += num;
            }
        }
        return sum;
    }
}