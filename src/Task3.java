import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/**
 * Вариант №5 — Картинка 3, Задание 1.
 * Вычислить сумму: S = sum_{i=2..n} (e^x + i) / ((i+1)!)
 * По условию можно взять значения по умолчанию: n = 10, x = 1.0.
 */
public class Task3 {
    public static void main(String[] args) throws IOException {
        Locale.setDefault(Locale.US);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int nDefault = 10;
        double xDefault = 1.0;

        System.out.println("Задание 3 (ряд). Значения по умолчанию: n = 10, x = 1.0");
        System.out.println("Чтобы оставить значение по умолчанию — просто нажмите Enter.");

        System.out.print("Введите n (целое ≥ 2) [по умолчанию 10]: ");
        String nStr = br.readLine();
        int n = nDefault;
        if (nStr != null && !nStr.trim().isEmpty()) {
            try {
                n = Integer.parseInt(nStr.trim());
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод n. Использую значение по умолчанию 10.");
                n = nDefault;
            }
        }
        if (n < 2) {
            System.out.println("n должно быть ≥ 2. Исправлено на 2.");
            n = 2;
        }

        System.out.print("Введите x (вещественное) [по умолчанию 1.0]: ");
        String xStr = br.readLine();
        double x = xDefault;
        if (xStr != null && !xStr.trim().isEmpty()) {
            try {
                x = Double.parseDouble(xStr.trim());
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод x. Использую значение по умолчанию 1.0.");
                x = xDefault;
            }
        }

        // Итеративно считаем факториал (i+1)! без повторного вычисления с нуля
        double sum = 0.0;
        double fact = 2.0; // это 2!; на первой итерации (i=2) умножим на (i+1)=3 и получим 3!
        for (int i = 2; i <= n; i++) {
            fact *= (i + 1); // теперь fact = (i+1)!
            double term = (Math.exp(x) + i) / fact;
            sum += term;
        }

        System.out.println("Результат вычисления суммы:");
        System.out.printf(" S = %.12f%n", sum);
    }
}
