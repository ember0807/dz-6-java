import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.util.function.*;
@FunctionalInterface
interface QuadFunction<T> {
    T apply(T a, T b, T c, T d);
}

public class Task3 {
    public static void main(String[] args) {
        QuadFunction<Integer> maxOfFour = (a, b, c, d) -> Math.max(Math.max(a, b), Math.max(c, d));
        QuadFunction<Double> minOfFour = (a, b, c, d) -> Math.min(Math.min(a, b), Math.min(c, d));

        System.out.println("Макс: " + maxOfFour.apply(1, 10, 5, 3));
        System.out.println("Мин: " + minOfFour.apply(1.5, -2.0, 10.1, 0.0));
    }
}
