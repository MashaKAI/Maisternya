package Lab5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Інтерфейс для виконання пошуку (згідно з вимогою 2)
interface Searchable {
    void searchProductByName(String productName);
}

// 1. ЗОВНІШНІЙ КЛАС: Платіж
class Payment implements Searchable {
    private int paymentId;
    private String customerName;
    private Cart cart; // Екземпляр внутрішнього класу

    // Конструктор зовнішнього класу
    public Payment(int paymentId, String customerName) {
        this.paymentId = paymentId;
        this.customerName = customerName;
        // Ініціалізація внутрішнього класу відбувається в межах об'єкта зовнішнього
        this.cart = this.new Cart(); 
        System.out.println("[ІНФО] Створено новий платіж №" + paymentId + " для клієнта: " + customerName);
    }

    public Cart getCart() {
        return cart;
    }

    // Реалізація методу пошуку через інтерфейс
    @Override
    public void searchProductByName(String productName) {
        System.out.println("\n[ПОШУК] Шукаємо товар '" + productName + "' у платежі №" + paymentId + "...");
        boolean found = false;
        
        for (Product p : cart.getProducts()) {
            if (p.getName().equalsIgnoreCase(productName)) {
                System.out.println("[ЗНАЙДЕНО] Товар є у кошику: " + p.getName() + " | Кількість: " + p.getQuantity() + " | Ціна: " + p.getPrice());
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("[РЕЗУЛЬТАТ] Товар '" + productName + "' у кошику ВІДСУТНІЙ.");
        }
    }

    // Метод для друку чеку (структурований вивід)
    public void printReceipt() {
        System.out.println("\n==================================================");
        System.out.println("                   ЧЕК ОПЛАТИ");
        System.out.println("==================================================");
        System.out.println("Клієнт: " + customerName + " | Номер платежу: " + paymentId);
        System.out.println("--------------------------------------------------");
        System.out.printf("| %-20s | %-10s | %-10s |\n", "Назва товару", "К-сть", "Ціна (грн)");
        System.out.println("--------------------------------------------------");
        
        double total = 0;
        for (Product p : cart.getProducts()) {
            System.out.printf("| %-20s | %-10d | %-10.2f |\n", p.getName(), p.getQuantity(), p.getPrice() * p.getQuantity());
            total += p.getPrice() * p.getQuantity();
        }
        
        System.out.println("--------------------------------------------------");
        System.out.printf("ЗАГАЛЬНА СУМА ДО СПЛАТИ: %.2f грн\n", total);
        System.out.println("==================================================");
    }

    // 2. ВНУТРІШНІЙ КЛАС: Кошик
    // Має доступ до полів зовнішнього класу (хоча тут це використовується мінімально для логіки)
    class Cart {
        private List<Product> products;

        public Cart() {
            this.products = new ArrayList<>();
            System.out.println("[ІНФО] Відкрито новий кошик для товарів.");
        }

        public void addProduct(String name, double price, int quantity) {
            products.add(new Product(name, price, quantity));
            System.out.println("[ДІЯ] До кошика додано: " + name + " (" + quantity + " шт.)");
        }

        public List<Product> getProducts() {
            return products;
        }
    }

    // 3. СТАТИЧНИЙ ВКЛАДЕНИЙ КЛАС: Товар
    // Використовується просто як структура даних, не потребує доступу до екземпляра Payment
    static class Product {
        private String name;
        private double price;
        private int quantity;

        public Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
    }
}

// Головний клас програми
public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Безушко М. С.");
        System.out.println("Лабораторна робота №5. Варіант 2");
        System.out.println("----------------------------------------\n");

        Scanner scanner = new Scanner(System.in);

        // Введення даних для створення платежу
        System.out.print("Введіть ім'я клієнта: ");
        String customerName = scanner.nextLine();
        
        Payment currentPayment = new Payment(1001, customerName);

        System.out.println("\n--- НАПОВНЕННЯ КОШИКА ---");
        while (true) {
            System.out.print("Введіть назву товару (або 'стоп' для завершення): ");
            String productName = scanner.nextLine();
            
            if (productName.equalsIgnoreCase("стоп")) {
                break;
            }

            try {
                System.out.print("Введіть ціну за одиницю: ");
                double price = Double.parseDouble(scanner.nextLine());

                System.out.print("Введіть кількість: ");
                int quantity = Integer.parseInt(scanner.nextLine());

                // Звертаємося до внутрішнього класу через зовнішній
                currentPayment.getCart().addProduct(productName, price, quantity);
                System.out.println("-------------------------");
            } catch (NumberFormatException e) {
                System.out.println("[ПОМИЛКА] Неправильний формат числа. Товар не додано. Спробуйте ще раз.");
                System.out.println("-------------------------");
            }
        }

        // Виведення структурованого чеку
        currentPayment.printReceipt();

        // Демонстрація пошуку за допомогою інтерфейсу
        System.out.println("\n--- ДЕМОНСТРАЦІЯ ПОШУКУ ---");
        System.out.print("Введіть назву товару для перевірки його наявності у чеку: ");
        String searchName = scanner.nextLine();
        
        // Виклик методу пошуку
        currentPayment.searchProductByName(searchName);

        System.out.println("\n[ГОТОВО] Програма завершила роботу.");
        scanner.close();
    }
}