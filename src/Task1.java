import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 1, Задание 1.
 * Вычислить значение выражения:
 * F = e^{-(x^2 + y^2)} * (cos(x/a) - sin(y/b)) / (cos^2(y/a) + sin^2(x/b))
 * Ввод: a, b, x, y (вещественные числа). Углы — в радианах.
 */
public class Task1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // чтобы точка использовалась как разделитель
        Scanner sc = new Scanner(System.in);

        System.out.println("Задание 1 (формула). Введите значения переменных a, b, x, y (через пробел):");
        System.out.print("a b x y = ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        if (a == 0.0) {
            System.out.println("Ошибка: a не должно быть равно 0 (деление на ноль в x/a и y/a).");
            return;
        }
        if (b == 0.0) {
            System.out.println("Ошибка: b не должно быть равно 0 (деление на ноль в y/b и x/b).");
            return;
        }

        double exponent = Math.exp(-(x * x + y * y));
        double numerator = Math.cos(x / a) - Math.sin(y / b);
        double denominator = Math.pow(Math.cos(y / a), 2) + Math.pow(Math.sin(x / b), 2);

        if (Math.abs(denominator) < 1e-15) {
            System.out.println("Ошибка: знаменатель равен нулю. Проверьте значения параметров.");
            return;
        }

        double F = exponent * numerator / denominator;

        System.out.println("Результат вычисления:");
        System.out.printf(" e^{-(x^2+y^2)} = %.6f%n", exponent);
        System.out.printf(" числитель = cos(x/a) - sin(y/b) = %.6f%n", numerator);
        System.out.printf(" знаменатель = cos^2(y/a) + sin^2(x/b) = %.6f%n", denominator);
        System.out.println("----------------------------------------");
        System.out.printf(" F = %.10f%n", F);
    }
}
