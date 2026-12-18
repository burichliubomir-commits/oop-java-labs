package L03.task2;

import java.util.Scanner;

interface Shape {
    double GetArea();
}

class Square implements Shape {
    double A;

    Square(double A) {
        this.A = A;
    }

    @Override
    public double GetArea() {
        return A * A;
    }

    public double GetPerimeter() {
        return 4 * A;
    }
}

class Circle implements Shape {
    double R;

    Circle(double R) {
        this.R = R;
    }

    @Override
    public double GetArea() {
        return Math.PI * R * R;
    }

    public double GetCircumference() {
        return 2 * Math.PI * R;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введіть значення сторони квадрата в cм:");
        double a = scan.nextDouble();

        Square square = new Square(a);
        Shape s = square;

        double area_square = s.GetArea();
        double perimeter_square = square.GetPerimeter();

        System.out.println("Площа квадрата: " + area_square + " см.");
        System.out.println("Периметр квадрата: " + perimeter_square + " см.");

        System.out.println("Введіть значення радіуса круга в cм:");
        double r = scan.nextDouble();

        Circle circle = new Circle(r);
        Shape n = circle;

        double area_circle = n.GetArea();
        double circumference_circle = circle.GetCircumference();

        System.out.println("Площа круга: " + area_circle + " см.");
        System.out.println("Довжина кола: " + circumference_circle + " см.");
    }
}