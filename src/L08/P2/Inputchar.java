package L08.P2;

import java.io.*;

public class Inputchar {
    public static void main(String[] args) throws Exception {
        try {
            FileReader myFile = new FileReader("fl.txt");

            while (myFile.ready()) {
                System.out.print((char) myFile.read());
            }

            myFile.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}