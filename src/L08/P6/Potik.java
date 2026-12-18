package L08.P6;

import java.io.*;

public class Potik {
    public static void main(String[] args) throws Exception {
        try {
            Reader input = new FileReader("f1.txt");
            Writer output = new FileWriter("f2.txt");

            String myKey = "JAVA";
            int index = 0;
            int x;

            while (input.ready()) {
                x = myKey.charAt(index);
                index++;
                if (index == myKey.length()) {
                    index = 0;
                }
                output.write(input.read() ^ x);
            }

            input.close();
            output.flush();
            output.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}