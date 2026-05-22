package Lab1;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // 1. Виведення прізвища та ініціалів розробника
        System.out.println("Розробник: Безушко М. С.]");
        System.out.println("--------------------------------");

        // 2. Ініціалізація двовимірного масиву (матриці 2х2)
        int[][] matrixA = new int[2][2];
        Random random = new Random();

        // 3. Заповнення матриці випадковими числами (від -10 до 10)
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[i].length; j++) {
                matrixA[i][j] = random.nextInt(21) - 10;
            }
        }

        // 4. Виведення матриці А у консоль
        System.out.println("Матриця А:");
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[i].length; j++) {
                // Використовуємо %4d для вирівнювання чисел по правому краю
                System.out.printf("%4d", matrixA[i][j]);
            }
            System.out.println(); // Перехід на новий рядок після кожного рядка матриці
        }
        System.out.println("--------------------------------");

        // 5. Обчислення визначника матриці А(2,2)
        // Формула: Det A = A(0,0)*A(1,1) - A(0,1)*A(1,0)
        int det = (matrixA[0][0] * matrixA[1][1]) - (matrixA[0][1] * matrixA[1][0]);

        // 6. Виведення визначника
        System.out.println("Визначник Det = " + det);
    }
}