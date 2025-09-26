import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 2, Задание 1.
 * Табулирование функции на отрезке [a, b] с шагом h с использованием цикла for.
 * y = { 7*sqrt(|x-1|) - 11,  x < -3
 *     { x,                    -3 <= x <= 3
 *     { 7*sqrt(x+1) + 11,     x > 3
 */
public class Task2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Задание 2 (табулирование). Введите a, b и шаг h (через пробел):");
        System.out.print("a b h = ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double h = sc.nextDouble();

        if (h == 0) {
            System.out.println("Шаг h не должен быть равен нулю.");
            return;
        }

        // Обеспечим корректное направление шага
        if ((b - a) * h < 0) {
            h = -h;
        }

        System.out.println("Таблица значений функции y(x):");
        System.out.println("-----------------------------------------");
        System.out.printf("%10s | %14s%n", "x", "y");
        System.out.println("-----------------------------------------");

        // Чтобы гарантировать включение правой границы с учётом ошибок округления
        int steps = (int) Math.floor((b - a) / h);
        double x = a;
        for (int k = 0; ; k++) {
            double y;
            if (x < -3.0) {
                y = 7.0 * Math.sqrt(Math.abs(x - 1.0)) - 11.0;
            } else if (x <= 3.0) {
                y = x;
            } else { // x > 3
                y = 7.0 * Math.sqrt(x + 1.0) + 11.0;
            }
            System.out.printf(Locale.US, "%10.4f | %14.6f%n", x, y);

            if ((h > 0 && x >= b) || (h < 0 && x <= b)) break;
            x += h;

            // Защита от накопления ошибки: если следующий шаг перепрыгнет b — завершим на b
            if ((h > 0 && x > b) || (h < 0 && x < b)) x = b;
        }
        System.out.println("-----------------------------------------");
    }
}
