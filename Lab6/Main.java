package Lab6;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// Допоміжний клас для зберігання координат точки
class Point {
    double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Відстань між двома точками
    public double distanceTo(Point other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        // Порівнюємо координати з невеликою похибкою для чисел з рухомою комою
        return Math.abs(point.x - x) < 0.0001 && Math.abs(point.y - y) < 0.0001;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Math.round(x * 1000), Math.round(y * 1000));
    }
    
    @Override
    public String toString() {
        return String.format("(%.1f; %.1f)", x, y);
    }
}

// Клас Трикутник
class Triangle {
    Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Визначення типу трикутника
    public String getTriangleType() {
        double sideA = b.distanceTo(c);
        double sideB = a.distanceTo(c);
        double sideC = a.distanceTo(b);

        // Сортуємо сторони для зручності перевірок (гіпотенуза буде останньою)
        double[] sides = {sideA, sideB, sideC};
        java.util.Arrays.sort(sides);
        double s1 = sides[0], s2 = sides[1], s3 = sides[2];

        // Перевірка, чи існує такий трикутник
        if (s1 + s2 <= s3) {
            return "Не є дійсним трикутником";
        }

        // Похибка для порівняння типу double
        double epsilon = 0.0001;
        StringBuilder type = new StringBuilder();

        // Перевірка сторін
        if (Math.abs(s1 - s2) < epsilon && Math.abs(s2 - s3) < epsilon) {
            type.append("Рівносторонній ");
        } else if (Math.abs(s1 - s2) < epsilon || Math.abs(s2 - s3) < epsilon) {
            type.append("Рівнобедрений ");
        } else {
            type.append("Різносторонній ");
        }

        // Перевірка на прямокутний (Теорема Піфагора: a^2 + b^2 = c^2)
        if (Math.abs((s1 * s1 + s2 * s2) - (s3 * s3)) < epsilon) {
            type.append("та Прямокутний");
        }

        return type.toString().trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Triangle triangle = (Triangle) o;
        // Трикутники рівні, якщо їх вершини збігаються (для спрощення перевіряємо точний збіг точок)
        return (a.equals(triangle.a) && b.equals(triangle.b) && c.equals(triangle.c));
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }

    @Override
    public String toString() {
        return "Трикутник [" + a + ", " + b + ", " + c + "]";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Розробник: Безушко М. С.");
        System.out.println("Лабораторна робота №6. Варіант 2");
        System.out.println("----------------------------------------\n");

        // Створення множини HashSet
        Set<Triangle> triangles = new HashSet<>();

        // 1. Додаємо прямокутний різносторонній (сторони 3, 4, 5)
        triangles.add(new Triangle(new Point(0, 0), new Point(0, 3), new Point(4, 0)));
        
        // 2. Додаємо рівнобедрений
        triangles.add(new Triangle(new Point(0, 0), new Point(4, 0), new Point(2, 3)));
        
        // 3. Додаємо різносторонній
        triangles.add(new Triangle(new Point(0, 0), new Point(5, 0), new Point(1, 4)));
        
        // 4. Додаємо дублікат першого трикутника (HashSet не повинен його додати)
        triangles.add(new Triangle(new Point(0, 0), new Point(0, 3), new Point(4, 0)));

        System.out.println("У колекцію HashSet додано " + triangles.size() + " унікальних трикутників (один дублікат було проігноровано).\n");

        // Обробка колекції та виведення інформації
        int counter = 1;
        for (Triangle t : triangles) {
            System.out.println(counter + ". " + t);
            System.out.println("   Тип: " + t.getTriangleType());
            System.out.println("----------------------------------------");
            counter++;
        }
    }
}