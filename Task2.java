import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.util.function.*;
class Fraction {
    int num, den;
    Fraction(int num, int den) { this.num = num; this.den = den; }
    @Override
    public String toString() { return num + "/" + den; }
}

public class Task2 {
    public static void main(String[] args) {
        BinaryOperator<Fraction> add = (f1, f2) -> new Fraction(f1.num * f2.den + f2.num * f1.den, f1.den * f2.den);
        BinaryOperator<Fraction> sub = (f1, f2) -> new Fraction(f1.num * f2.den - f2.num * f1.den, f1.den * f2.den);
        BinaryOperator<Fraction> multiply = (f1, f2) -> new Fraction(f1.num * f2.num, f1.den * f2.den);
        BinaryOperator<Fraction> divide = (f1, f2) -> new Fraction(f1.num * f2.den, f1.den * f2.num);

        Fraction a = new Fraction(1, 2);
        Fraction b = new Fraction(1, 3);
        System.out.println("Сумма: " + add.apply(a, b));
        System.out.println("Произведение: " + multiply.apply(a, b));
    }
}
