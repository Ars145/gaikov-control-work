import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 1, Задание 3.
 * Вычисление по условию:
 * y = { e^{-x},            если x ≤ 0
 *     { cos(x * π / 2),    если 0 < x ≤ 1
 *     { 0,                 если x > 1
 */
public class Task1_3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 1, Задание 3. Введите x:");
        System.out.print("x = ");
        double x = sc.nextDouble();

        double y;
        if (x <= 0) {
            y = Math.exp(-x);
        } else if (x <= 1) {
            y = Math.cos(x * Math.PI / 2.0);
        } else {
            y = 0.0;
        }

        System.out.printf("y = %.12f%n", y);
    }
}
