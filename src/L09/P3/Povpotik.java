package L09.P3;

import java.io.*;

public class Povpotik {
    public static void main(String[] args) throws Exception {
        try {
            byte[] buf = new byte[10];
            System.out.println("Початковий потік");
            for (int i = 0; i < buf.length; i++) {
                buf[i] = (byte) (Math.random() * 10);
                System.out.println(buf[i]);
            }

            PushbackInputStream push = new PushbackInputStream(new ByteArrayInputStream(buf));
            int max = 0;
            int current = 0;
            while (push.available() > 0) {
                current = push.read();
                if (max <= current) {
                    max = current;
                } else {
                    push.unread(current);
                    break;
                }
            }

            System.out.println("MAX LOCAL = " + max);
            System.out.println("Залишковий потік");
            while (push.available() > 0) {
                System.out.print(push.read() + " ");
            }
            push.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}