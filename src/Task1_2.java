import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 1, Задание 2.
 * F = [tg(a*x/y) - ctg(b*y/a)] / (a*x^2 + b*y^2) * e^{sqrt(a*x) + sqrt(b*y)}
 * Ограничения области определения: y ≠ 0, a ≠ 0, a*x ≥ 0, b*y ≥ 0, tan(b*y/a) ≠ 0, a*x^2 + b*y^2 ≠ 0.
 */
public class Task1_2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 1, Задание 2. Введите a, b, x, y (через пробел):");
        System.out.print("a b x y = ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        // Проверки области определения
        if (y == 0.0) {
            System.out.println("Ошибка: y не должно быть равно 0 (деление в a*x/y).");
            return;
        }
        if (a == 0.0) {
            System.out.println("Ошибка: a не должно быть равно 0 (деление в b*y/a и знаменателе).");
            return;
        }
        double ax = a * x;
        double by = b * y;
        if (ax < 0) {
            System.out.println("Ошибка: подкоренное выражение sqrt(a*x) должно быть неотрицательным.");
            return;
        }
        if (by < 0) {
            System.out.println("Ошибка: подкоренное выражение sqrt(b*y) должно быть неотрицательным.");
            return;
        }

        double z1 = a * x / y;          // аргумент тангенса
        double z2 = b * y / a;          // аргумент котангенса
        double tanZ2 = Math.tan(z2);
        if (Math.abs(tanZ2) < 1e-15) {
            System.out.println("Ошибка: ctg(b*y/a) не определён (tan(b*y/a) = 0).");
            return;
        }
        double numerator = Math.tan(z1) - 1.0 / tanZ2; // ctg(t) = 1/tan(t)

        double denominator = a * x * x + b * y * y;
        if (Math.abs(denominator) < 1e-15) {
            System.out.println("Ошибка: знаменатель a*x^2 + b*y^2 равен нулю.");
            return;
        }

        double exponent = Math.exp(Math.sqrt(ax) + Math.sqrt(by));
        double F = (numerator / denominator) * exponent;

        System.out.println("Результат вычисления:");
        System.out.printf(" tan(a*x/y) = %.8f%n", Math.tan(z1));
        System.out.printf(" ctg(b*y/a) = %.8f%n", 1.0 / tanZ2);
        System.out.printf(" числитель = %.8f%n", numerator);
        System.out.printf(" знаменатель = %.8f%n", denominator);
        System.out.printf(" e^{sqrt(ax)+sqrt(by)} = %.8f%n", exponent);
        System.out.println("----------------------------------------");
        System.out.printf(" F = %.12f%n", F);
    }
}
