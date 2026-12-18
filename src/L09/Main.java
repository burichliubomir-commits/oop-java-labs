package L09;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        try {
            int n = 10;
            int m = 3;
            int a = 5;
            int b = 50;

            Vector<InputStream> myVector = new Vector<>();

            for (int k = 1; k <= m; k++) {
                byte[] buf = new byte[n];
                System.out.println("Потік №" + k + ":");
                for (int i = 0; i < buf.length; i++) {
                    buf[i] = (byte) (a + (int) (Math.random() * (b - a + 1)));
                    System.out.print(buf[i] + " ");
                }
                System.out.println();

                InputStream in = new ByteArrayInputStream(buf);
                myVector.add(in);
            }

            Enumeration<InputStream> num = myVector.elements();
            SequenceInputStream inAll = new SequenceInputStream(num);

            int countAll = 0;
            System.out.println("\nПослідовний сумарний потік:");
            int x;
            while ((x = inAll.read()) != -1) {
                System.out.print(x + " ");
                countAll++;
            }
            System.out.println("\nЗагальна кількість елементів = " + countAll);

            inAll.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
