package L10;

import javax.swing.JFrame;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;

public class Main {
    public static void main(String[] args) {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

        // 1st method
        JFrame myWindow1 = new JFrame("Повний екран");
        myWindow1.setSize(screen.width, screen.height);
        myWindow1.setLocation(0, 0);
        myWindow1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myWindow1.setVisible(true);

        Dimension dim1 = myWindow1.getSize();
        Point p1 = myWindow1.getLocation();
        System.out.println("Спосіб 1:");
        System.out.println("Size: " + dim1.width + "x" + dim1.height);
        System.out.println("Location: x=" + p1.x + ", y=" + p1.y);
        System.out.println("Title: " + myWindow1.getTitle());
        System.out.println("Стан: " + myWindow1.isVisible());

        // 2nd method
        Vikno2 myWindow2 = new Vikno2("Повний екран", 0, 0, screen.width, screen.height);

        Dimension dim2 = myWindow2.getSize();
        Point p2 = myWindow2.getLocation();
        System.out.println("\nСпосіб 2:");
        System.out.println("Size: " + dim2.width + "x" + dim2.height);
        System.out.println("Location: x=" + p2.x + ", y=" + p2.y);
        System.out.println("Title: " + myWindow2.getTitle());
        System.out.println("Стан: " + myWindow2.isVisible());
    }
}

class Vikno2 extends JFrame {
    public Vikno2(String title, int x, int y, int width, int height) {
        setTitle(title);
        setBounds(x, y, width, height);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}