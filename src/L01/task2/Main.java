package L01.task2;
public class Main {
    public static void main(String[] args) {
        double y;
        double x = 0;
        while(x <= 2) {
            if (x < 1.0) {
                y = 2 * Math.pow(x, 2) + 4;
            } else {
                y = 2 * Math.log(x) + x;
            }
            System.out.printf("При x = %.1f, y = %.4f%n", x, y);
            x+=0.2;
        }
    }
}