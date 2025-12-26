import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.util.function.*;
import java.util.function.IntPredicate;

public class Task4 {
    public static void main(String[] args) {
        int[] numbers = {1, -2, 3, 4, -5, 10, 20};

        // Вызовы метода с разными лямбдами
        System.out.println("Равно 10: " + sumWithCondition(numbers, x -> x == 10));
        System.out.println("Вне диапазона [2, 5]: " + sumWithCondition(numbers, x -> x < 2 || x > 5));
        System.out.println("Положительные: " + sumWithCondition(numbers, x -> x > 0));
        System.out.println("Отрицательные: " + sumWithCondition(numbers, x -> x < 0));
    }

    // Метод, принимающий лямбду как параметр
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
