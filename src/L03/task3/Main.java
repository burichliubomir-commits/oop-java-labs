package L03.task3;

import java.util.Scanner;

interface Shape {
    double GetArea();
    void displayInfo();
}

class Square implements Shape {
    double A;

    Square(double A) {
        this.A = A;
    }

    @Override
    public void displayInfo() {
        System.out.println("Обчислення для фігури");
    }

    @Override
    public double GetArea() {
        return A * A;
    }


    public double GetPerimeter() {
        return 4 * A;
    }

    public double GetDiagonal() {
        return A * Math.sqrt(2);
    }
}

class Circle implements Shape {
    double R;

    Circle(double R) {
        this.R = R;
    }

    @Override
    public void displayInfo() {
        System.out.println("Обчислення для фігури");
    }

    @Override
    public double GetArea() {
        return Math.PI * R * R;
    }

    public double GetCircumference() {
        return 2 * Math.PI * R;
    }

    public double GetDiameter() {
        return 2 * R;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введіть значення сторони квадрата в см:");
        double a = scan.nextDouble();

        Square square = new Square(a);
        square.displayInfo();
        System.out.println("Площа квадрата: " + square.GetArea() + " см²");
        System.out.println("Периметр квадрата: " + square.GetPerimeter() + " см");
        System.out.println("Діагональ квадрата: " + square.GetDiagonal() + " см\n");

        System.out.println("Введіть значення радіуса круга в см:");
        double r = scan.nextDouble();

        Circle circle = new Circle(r);
        circle.displayInfo();
        System.out.println("Площа круга: " + circle.GetArea() + " см²");
        System.out.println("Довжина кола: " + circle.GetCircumference() + " см");
        System.out.println("Діаметр круга: " + circle.GetDiameter() + " см");
    }
}