package Lab3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

// Клас, що описує сутність "Покупець"
class Customer {
    private String surname;
    private String address;
    private long creditCardNumber;
    private long bankAccountNumber;

    // Конструктор класу
    public Customer(String surname, String address, long creditCardNumber, long bankAccountNumber) {
        this.surname = surname;
        this.address = address;
        this.creditCardNumber = creditCardNumber;
        this.bankAccountNumber = bankAccountNumber;
    }

    // Геттери для доступу до полів
    public String getSurname() {
        return surname;
    }

    public long getCreditCardNumber() {
        return creditCardNumber;
    }

    // Метод для виведення заголовка таблиці
    public static void printTableHeader() {
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-20s | %-20s | %-20s |\n", "Прізвище", "Адреса", "Номер кред. картки", "Номер рахунку");
        System.out.println("------------------------------------------------------------------------------------------");
    }

    // Метод для виведення даних об'єкта у вигляді рядка таблиці
    public void printTableRow() {
        System.out.printf("| %-15s | %-20s | %-20d | %-20d |\n", surname, address, creditCardNumber, bankAccountNumber);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Безушко М. С.");
        System.out.println("Лабораторна робота №3. Варіант 2\n");

        // 1. Створення масиву об'єктів (розмірністю 5)
        Customer[] customers = {
                new Customer("Шевченко", "Київ, вул. Хрещатик", 4444555566667777L, 1000000012L),
                new Customer("Бойко", "Львів, пл. Ринок", 1111222233334444L, 1000000015L),
                new Customer("Коваленко", "Одеса, вул. Дерибасівська", 5555666677778888L, 1000000011L),
                new Customer("Ткаченко", "Харків, пр. Науки", 9999888877776666L, 1000000019L),
                new Customer("Мельник", "Дніпро, пр. Яворницького", 2222333344445555L, 1000000014L)
        };

        // Виведення початкових даних
        System.out.println("--- ПОЧАТКОВИЙ СПИСОК ПОКУПЦІВ ---");
        printCustomerTable(customers);

        // 2. Завдання 1: Отримати список покупців у алфавітному порядку
        System.out.println("\n--- СПИСОК ПОКУПЦІВ У АЛФАВІТНОМУ ПОРЯДКУ ---");
        // Створюємо копію масиву, щоб не змінювати оригінальний
        Customer[] sortedCustomers = Arrays.copyOf(customers, customers.length);
        Arrays.sort(sortedCustomers, Comparator.comparing(Customer::getSurname));
        printCustomerTable(sortedCustomers);

        // 3. Завдання 2: Пошук за діапазоном номера кредитної картки (з обробкою виключень)
        Scanner scanner = new Scanner(System.in);
        long minCard = 0;
        long maxCard = 0;

        System.out.println("\n--- ПОШУК ЗА ДІАПАЗОНОМ КРЕДИТНОЇ КАРТКИ ---");
        
        // Цикл для повторення вводу у разі помилки (механізм обробки виключень)
        while (true) {
            try {
                System.out.print("Введіть початкове значення діапазону (напр. 1000000000000000): ");
                minCard = scanner.nextLong();
                
                System.out.print("Введіть кінцеве значення діапазону (напр. 5000000000000000): ");
                maxCard = scanner.nextLong();

                if (minCard > maxCard) {
                    System.out.println("Помилка: початкове значення не може бути більшим за кінцеве. Спробуйте ще раз.\n");
                    continue;
                }
                
                // Якщо помилок немає, виходимо з циклу вводу
                break;
            } catch (InputMismatchException e) {
                System.out.println("Помилка типу даних: введено недопустимі символи. Очікується ціле число. Спробуйте ще раз.\n");
                scanner.nextLine(); // Очищення буфера сканера від неправильного вводу
            }
        }

        // Виконання пошуку
        System.out.println("\nРезультати пошуку:");
        boolean found = false;
        
        Customer.printTableHeader();
        for (Customer c : customers) {
            if (c.getCreditCardNumber() >= minCard && c.getCreditCardNumber() <= maxCard) {
                c.printTableRow();
                found = true;
            }
        }
        
        if (found) {
            System.out.println("------------------------------------------------------------------------------------------");
        } else {
            // Якщо результатів немає, виводимо повідомлення (згідно з методичними вказівками)
            System.out.println("| Відсутні дані за заданим критерієм пошуку                                              |");
            System.out.println("------------------------------------------------------------------------------------------");
        }

        scanner.close();
    }

    // Допоміжний метод для виведення масиву у вигляді таблиці
    private static void printCustomerTable(Customer[] array) {
        Customer.printTableHeader();
        for (Customer c : array) {
            c.printTableRow();
        }
        System.out.println("------------------------------------------------------------------------------------------");
    }
}