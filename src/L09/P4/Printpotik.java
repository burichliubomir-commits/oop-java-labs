package L09.P4;

import java.io.*;

public class Printpotik {
    public static void main(String[] args) throws Exception {
        try {
            OutputStream out = new FileOutputStream("f1.txt");
            PrintStream ps = new PrintStream(out);
            ps.print("Запис величини логічного типу: ");
            ps.println(true);
            ps.print("Запис величини цілого типу: ");
            ps.println(576937421);
            ps.print("Запис величини дійсного типу float: ");
            ps.println(78.345f);
            ps.print("Запис величини дійсного типу double: ");
            ps.println(37526.1289);
            ps.print("Запис величини символьного типу: ");
            ps.println('A');
            ps.flush();
            ps.close();
            System.out.println("Дані успішно записано у файл f1.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}