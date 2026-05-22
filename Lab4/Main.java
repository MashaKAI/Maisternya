package Lab4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Безушко М. С.");
        System.out.println("Лабораторна робота №4. Варіант 2");
        System.out.println("----------------------------------------\n");

        Scanner scanner = new Scanner(System.in);

        // 1. Введення шляхів до файлів з клавіатури
        System.out.print("Введіть шлях до ВХІДНОГО Java-файлу (наприклад, src/Test.java): ");
        String inputFilePath = scanner.nextLine();

        System.out.print("Введіть шлях до ВИХІДНОГО (результуючого) файлу: ");
        String outputFilePath = scanner.nextLine();

        System.out.println("\n[ПРОЦЕС] Початок обробки файлів...");

        // Перевірка наявності вхідного файлу
        File inputFile = new File(inputFilePath);
        if (!inputFile.exists()) {
            System.out.println("[ПОМИЛКА] Вхідний файл за вказаним шляхом не знайдено!");
            scanner.close();
            return;
        }

        StringBuilder fileContent = new StringBuilder();

        // 2. Читання вхідного файлу за допомогою BufferedReader
        System.out.println("[ІНФО] Відкриття та читання вхідного файлу: " + inputFile.getName());
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append(System.lineSeparator());
            }
            System.out.println("[УСПІХ] Читання файлу завершено. Прочитано символів: " + fileContent.length());
        } catch (IOException e) {
            System.out.println("[ПОМИЛКА] Під час читання файлу виникла помилка: " + e.getMessage());
            scanner.close();
            return;
        }

        // 3. Обробка текстових даних
        String originalText = fileContent.toString();
        System.out.println("[ПРОЦЕС] Початок модифікації тексту коду...");

        // Модифікація А: Заміна \bpublic\b на private (\b гарантує, що ми міняємо окреме слово, а не частину іншого слова)
        System.out.println("[ІНФО] Заміна модифікаторів доступу 'public' на 'private'...");
        String modifiedText = originalText.replaceAll("\\bpublic\\b", "private");

        // Модифікація Б: Заміна коментарів /*...*/ на коментарі типу //
        System.out.println("[ІНФО] Пошук та трансформація багаторядкових коментарів /* ... */ ...");
        modifiedText = convertMultiLineComments(modifiedText);

        System.out.println("[УСПІХ] Модифікація тексту завершена.");

        // 4. Запис результату у вихідний файл за допомогою BufferedWriter
        File outputFile = new File(outputFilePath);
        System.out.println("[ІНФО] Запис результатів у файл: " + outputFile.getName());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(modifiedText);
            System.out.println("[УСПІХ] Дані успішно записані у файл: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("[ПОМИЛКА] Під час запису у вихідний файл виникла помилка: " + e.getMessage());
        }

        System.out.println("\n----------------------------------------");
        System.out.println("[ГОТОВО] Програма завершила роботу.");
        scanner.close();
    }

    /**
     * Метод для пошуку коментарів /* ... *&#47; та їх заміни на однорядкові //
     */
    private static String convertMultiLineComments(String text) {
        // Регулярний вираз для пошуку блоків /* ... */ з урахуванням багаторядковості
        Pattern commentPattern = Pattern.compile("/\\*([\\s\\S]*?)\\*/");
        Matcher matcher = commentPattern.matcher(text);
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            // Отримуємо внутрішній вміст коментаря (без /* та */)
            String innerContent = matcher.group(1);
            
            // Розбиваємо контент коментаря на окремі рядки
            String[] lines = innerContent.split("\\r?\\n");
            StringBuilder replacement = new StringBuilder();

            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];
                
                // Якщо це перший рядок і він порожній після /* (часто буває при переносі тексту на новий рядок)
                if (i == 0 && line.trim().isEmpty()) {
                    replacement.append("//").append(System.lineSeparator());
                    continue;
                }

                // Замінюємо традиційну зірочку багаторядкового коментаря, якщо вона є попереду
                if (line.trim().startsWith("*")) {
                    // Прибираємо зірочку та додаємо //
                    line = line.replaceFirst("\\*", "");
                }
                
                replacement.append("//").append(line);
                
                if (i < lines.length - 1) {
                    replacement.append(System.lineSeparator());
                }
            }
            
            // Захищаємо символи заміни від спецсимволів регулярних виразів ($ та \)
            matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement.toString()));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}