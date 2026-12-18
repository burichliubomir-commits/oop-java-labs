package L01.task1;

public class Main {
    public static void main(String[] args) {
        double y;
        for (double x = -5; x <= 5; x++) {
            y = Math.sin(x) + Math.cos(x);
            System.out.printf("При x = %.1f, y = %.4f%n", x, y);
        }
    }
}