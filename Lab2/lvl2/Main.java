package Lab2.lvl2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Розробник: Безушко М. С.");
        System.out.println("--------------------------------\n");

        // 1. Задаємо довільний текст строковим літералом (з кількох речень та рядків)
        String originalText = "Це перший рядок нашого довільного тексту.\n" +
                              "Тут є (частина тексту, яку ми хочемо видалити) за допомогою програми.\n" +
                              "А це вже третій рядок для демонстрації роботи методів.";

        // 2. Виводимо початковий текст
        System.out.println("ПОЧАТКОВИЙ ТЕКСТ:");
        System.out.println(originalText);
        System.out.println("--------------------------------\n");

        // 3. Введення додаткових даних з клавіатури
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введіть перший символ (після якого почнеться видалення, наприклад '('): ");
        char startChar = scanner.nextLine().charAt(0);
        
        System.out.print("Введіть другий символ (перед яким закінчиться видалення, наприклад ')'): ");
        char endChar = scanner.nextLine().charAt(0);

        // 4. Виводимо параметри, що використовувались для зміни тексту
        System.out.println("\n--------------------------------");
        System.out.println("ВХІДНІ ПАРАМЕТРИ:");
        System.out.println("Початковий символ: '" + startChar + "'");
        System.out.println("Кінцевий символ: '" + endChar + "'");
        System.out.println("--------------------------------\n");

        // 5. Обробка тексту
        String modifiedText = originalText;
        
        // Знаходимо індекс першого входження початкового символу
        int startIndex = originalText.indexOf(startChar);
        
        if (startIndex != -1) {
            // Знаходимо індекс кінцевого символу, але шукаємо ТІЛЬКИ ПІСЛЯ початкового
            int endIndex = originalText.indexOf(endChar, startIndex + 1);
            
            if (endIndex != -1) {
                // Вирізаємо частину тексту МІЖ заданими символами.
                // Самі символи ми залишаємо. Щоб видалити і їх також, 
                // формула була б: substring(0, startIndex) + substring(endIndex + 1)
                modifiedText = originalText.substring(0, startIndex + 1) + originalText.substring(endIndex);
            } else {
                System.out.println("Помилка: Кінцевий символ '" + endChar + "' не знайдено після початкового.");
            }
        } else {
            System.out.println("Помилка: Початковий символ '" + startChar + "' не знайдено у тексті.");
        }

        // 6. Виводимо змінений текст
        System.out.println("ЗМІНЕНИЙ ТЕКСТ:");
        System.out.println(modifiedText);
        
        // Закриваємо сканер (хороша практика)
        scanner.close();
    }
}