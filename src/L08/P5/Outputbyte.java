package L08.P5;

import java.io.*;

public class Outputbyte {
    public static void main(String[] args) throws Exception {
        try {
            FileOutputStream myFile = new FileOutputStream("fl.txt", true);
            int myKey;
            System.out.println("Для виходу з програми введіть символ q і натисніть Enter");

            while ((myKey = System.in.read()) != 'q') {
                myFile.write(myKey);
            }

            myFile.flush();
            myFile.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}