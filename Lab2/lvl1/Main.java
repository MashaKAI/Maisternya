package Lab2.lvl1;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Безушко М. С.]");
        System.out.println("--------------------------------");

        int count = 20; // Кількість випадкових чисел для генерації
        Random random = new Random();
        String[] textNumbers = new String[count];

        System.out.println("Згенеровані випадкові 4-значні числа:");
        for (int i = 0; i < count; i++) {
            // 1. Формуємо випадкове ціле число від 1000 до 9999
            int randomNum = 1000 + random.nextInt(9000);
            
            // 2. Одразу перетворюємо його у рядковий літерал (String)
            textNumbers[i] = String.valueOf(randomNum);
            System.out.print(textNumbers[i] + " ");
        }

        System.out.println("\n\nЧисла, у яких ТІЛЬКИ ДВІ однакові цифри:");
        
        // 3. Обробляємо масив рядків
        for (String numberStr : textNumbers) {
            if (hasExactlyTwoIdenticalDigits(numberStr)) {
                System.out.println(numberStr);
            }
        }
    }

    /**
     * Метод, який використовує виключно інструменти класу String
     * для перевірки умови: "тільки дві однакові цифри"
     */
    private static boolean hasExactlyTwoIdenticalDigits(String str) {
        int pairCount = 0;

        // Проходимо по кожному символу (цифрі) в рядку
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            int occurrences = 0;

            // Рахуємо, скільки разів поточний символ зустрічається в усьому рядку
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == currentChar) {
                    occurrences++;
                }
            }

            // Якщо цифра зустрічається рівно 2 рази, фіксуємо це
            if (occurrences == 2) {
                pairCount++;
            }
        }

        // Якщо в рядку тільки дві однакові цифри, то лічильник pairCount 
        // спрацює рівно два рази (для першої і для другої однакової цифри).
        return pairCount == 2;
    }
}
