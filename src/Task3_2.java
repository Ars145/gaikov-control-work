import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 3, Задание 2.
 * По заданной последовательности x1..xn (n ≤ 40) построить последовательность y1..ym,
 * исключив нулевые элементы. Определить количество оставшихся элементов m.
 */
public class Task3_2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 3, Задание 2. Введите n (n ≤ 40):");
        System.out.print("n = ");
        int n = sc.nextInt();
        if (n < 0) n = 0;
        if (n > 40) {
            System.out.println("Предупреждение: n > 40, обрежу до 40.");
            n = 40;
        }

        double[] x = new double[n];
        System.out.println("Введите " + n + " чисел (через пробел/перевод строки):");
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextDouble();
        }

        // Фильтрация нулей
        double[] y = new double[n];
        int m = 0;
        for (double v : x) {
            if (v != 0.0) {
                y[m++] = v;
            }
        }
        double[] yTrimmed = Arrays.copyOf(y, m);

        System.out.println("Результат:");
        System.out.println("Исключены элементы, равные 0.");
        System.out.println("Исходная последовательность x: " + Arrays.toString(x));
        System.out.println("Новая последовательность y: " + Arrays.toString(yTrimmed));
        System.out.println("Количество элементов m = " + m);
    }
}
