package L04;

import java.util.Objects;
import java.util.Scanner;

interface Shape {
    double GetArea();
    void displayInfo();
}

class Square implements Shape {
    private static int countA = 0;
    private double A;
    protected String name;

    {
        System.out.println("[Створюється новий об'єкт Square]");
        countA++;
    }

    public Square() { this(1.0, "Квадрат"); }
    public Square(double A, String name) {
        setA(A);
        setName(name);
    }

    @Override
    public void displayInfo() { System.out.println("Обчислення для фігури: " + getName()); }
    @Override
    public double GetArea() { return A * A; }

    protected String getName() { return name; }

    public double getA() { return this.A; }
    public void setName(String name) {
        this.name = name;
    }
    public void setA(double A) {
        if (A > 0) {
            this.A = A;
        } else {
            System.out.println("Сторона повинна бути більшою за 0! Встановлено значення за замовчуванням - 1.0");
            this.A = 1.0;
        }
    }

    public static int getCountA() { return countA; }
    public double GetPerimeter() { return 4 * A; }
    public double GetDiagonal() { return A * Math.sqrt(2); }

    public boolean compareByReference(Square other) {
        return this == other;

    }

    public boolean compareByValue(Square other) {
        if (other == null) return false;
        return this.A == other.A && Objects.equals(this.name, other.name);
    }

    public void compareArea(Circle other) {
        if (this.GetArea() > other.GetArea()) {
            System.out.println("Площа квадрата більша за площу круга.");
        } else if (this.GetArea() < other.GetArea()) {
            System.out.println("Площа квадрата менша за площу круга.");
        } else {
            System.out.println("Площі квадрата та круга рівні.");
        }
    }
}

class Circle implements Shape {
    private static int countR = 0;
    private double R;

    protected String name;

    {
        System.out.println("[Створюється новий об'єкт Circle]");
        countR++;
    }

    public Circle() { this(1.0); }
    public Circle(double R) { setR(R); }

    @Override
    public void displayInfo() { System.out.println("Обчислення для фігури: " + getName()); }
    @Override
    public double GetArea() { return Math.PI * R * R; }

    protected String getName() { return name; }

    public double getR() { return this.R; }
    public void setR(double R) {
        if (R > 0) {
            this.R = R;
        } else {
            System.out.println("Радіус повинен бути більшим за 0! Встановлено значення за замовчуванням - 1.0");
            this.R = 1.0;
        }
    }

    public static int getCountR() { return countR; }
    public double GetCircumference() { return 2 * Math.PI * R; }
    public double GetDiameter() { return 2 * R; }

    public boolean compareByReference(Circle other) {
        return this == other;
    }

    public boolean compareByValue(Circle other) {
        if (other == null) return false;
        return this.R == other.R;
    }

    public void compareArea(Square other) {
        if (this.GetArea() > other.GetArea()) {
            System.out.println("Площа круга більша за площу квадрата.");
        } else if (this.GetArea() < other.GetArea()) {
            System.out.println("Площа круга менша за площу квадрата.");
        } else {
            System.out.println("Площі круга та квадрата рівні.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введіть значення сторони квадрата в см:");
        double a = scan.nextDouble();
        System.out.println("Введіть значення назви квадрата:");
        String name = scan.next();

        Square square1 = new Square(a, name);
        Square square2 = new Square(10, "Квадрат-1");  // Другий об'єкт з тим самим значенням сторони// Посилання на той самий об'єкт square1

        square1.displayInfo();
        System.out.println("Площа квадрата: " + square1.GetArea() + " см²");
        System.out.println("Периметр квадрата: " + square1.GetPerimeter() + " см");
        System.out.println("Діагональ квадрата: " + square1.GetDiagonal() + " см\n");

        System.out.println("--- 1. Порівняння об'єктів одного класу (square1 vs square2) ---");
        System.out.println("За посиланням (==): " + square1.compareByReference(square2));
        System.out.println("За значенням (полі A): " + square1.compareByValue(square2));

        System.out.println("\n--- 2. Порівняння об'єктів одного класу (square1 vs square3) ---");
        System.out.println("За посиланням (==): " + square1.compareByReference(square2));
        System.out.println("За значенням (полі A): " + square1.compareByValue(square2));

        System.out.println("--- Статистика створених об'єктів ---");
        System.out.println("Створено квадратів: " + Square.getCountA());
    }
}