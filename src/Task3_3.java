import java.util.Locale;
import java.util.Scanner;

/**
 * Вариант №5 — Картинка 3, Задание 3.
 * Найти максимальный по абсолютной величине элемент матрицы
 * и вывести его значение и позицию (номер строки и столбца).
 */
public class Task3_3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Картинка 3, Задание 3. Введите размеры матрицы m и n (кол-во строк и столбцов):");
        System.out.print("m n = ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        if (m <= 0 || n <= 0) {
            System.out.println("Размеры должны быть положительными.");
            return;
        }

        double[][] a = new double[m][n];
        System.out.println("Введите элементы матрицы построчно (" + m + "x" + n + "):");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextDouble();
            }
        }

        double maxAbs = Math.abs(a[0][0]);
        int maxI = 0, maxJ = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                double valAbs = Math.abs(a[i][j]);
                if (valAbs > maxAbs) {
                    maxAbs = valAbs;
                    maxI = i;
                    maxJ = j;
                }
            }
        }

        System.out.println("Максимальный по |.| элемент матрицы:");
        System.out.printf("|a[i][j]| = %.8f, значение a[i][j] = %.8f%n", maxAbs, a[maxI][maxJ]);
        System.out.printf("Позиция (строка, столбец) = (%d, %d) [нумерация с 1]%n", (maxI + 1), (maxJ + 1));
    }
}
