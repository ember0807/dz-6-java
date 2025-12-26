import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.util.function.*;

public class Task1 {
    public static void main(String[] args) {
        // 1. Високосный год
        Predicate<Integer> isLeapYear = year -> (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println("2024 високосный? " + isLeapYear.test(2024));

        // 2. Дни между датами
        BiFunction<LocalDate, LocalDate, Long> daysBetween = (d1, d2) -> ChronoUnit.DAYS.between(d1, d2);
        System.out.println("Дней между: " + daysBetween.apply(LocalDate.of(2023, 1, 1), LocalDate.now()));

        // 3. Полных недель между датами
        BiFunction<LocalDate, LocalDate, Long> weeksBetween = (d1, d2) -> ChronoUnit.WEEKS.between(d1, d2);
        System.out.println("Недель между: " + weeksBetween.apply(LocalDate.of(2023, 1, 1), LocalDate.now()));

        // 4. День недели
        Function<LocalDate, DayOfWeek> getDayName = date -> date.getDayOfWeek();
        System.out.println("20 июля 1969 года это: " + getDayName.apply(LocalDate.of(1969, 7, 20)));
    }
}
