package L05;

interface Shape {
    double GetArea();
    void displayInfo();
}
interface Resizable { void resize(double factor); }
interface AdvancedShape extends Shape, Resizable { double GetPerimeter(); }
interface EventHandler { void execute(); }

class Square implements AdvancedShape {
    private double side;
    public Square(double side) {
        this.side = side > 0 ? side : 1.0;
    }
    @Override public double GetArea() { return side * side; }
    @Override public double GetPerimeter() { return 4 * side; }
    @Override public void resize(double factor) { this.side *= factor; }
    @Override public void displayInfo() { System.out.printf("Квадрат (а=%.1f): S=%.1f, P=%.1f\n", side, GetArea(), GetPerimeter()); }
    public double GetDiagonal() { return side * Math.sqrt(2); }
}

class Circle implements Shape, Resizable {
    private double radius;
    public Circle(double radius) { this.radius = radius > 0 ? radius : 1.0; }
    @Override public double GetArea() { return Math.PI * radius * radius; }
    @Override public void resize(double factor) { this.radius *= factor; }
    @Override public void displayInfo() { System.out.printf("Круг (r=%.1f): S=%.1f\n", radius, GetArea()); }
}

class Button {
    private EventHandler handler;
    public Button(EventHandler action) { this.handler = action; }
    public void click() { if (handler != null) handler.execute(); }
}

public class Main {
    public static void main(String[] args) {
        Square sqClass = new Square(5.0);
        Shape sqShape = new Square(3.0);
        AdvancedShape sqAdv = new Square(4.0);

        Shape anonRect = new Shape() {
            @Override public double GetArea() { return 4.0 * 6.0; }
            @Override public void displayInfo() { System.out.printf("Анонімний прямокутник: S=%.1f\n", GetArea()); }
        };

        System.out.printf("Діагональ: %.2f\n", ((Square) sqShape).GetDiagonal());

        read(sqClass);
        Shape created = create(false);

        Shape[] shapes = { sqClass, sqShape, sqAdv, anonRect, created };
        for (Shape s : shapes) {
             s.displayInfo();
        }

        Button btn = new Button(() -> System.out.println("Callback: Кнопка натиснута!"));
        btn.click();
    }

    static void read(Shape s) { s.displayInfo(); }
    static Shape create(boolean isSquare) { return isSquare ? new Square(2.0) : new Circle(2.0); }
}