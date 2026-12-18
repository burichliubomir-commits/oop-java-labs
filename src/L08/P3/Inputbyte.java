package L08.P3;

import java.io.*;

public class Inputbyte {
    public static void main(String[] args) throws Exception {
        try {
            FileInputStream myFile = new FileInputStream("fl.txt");

            BufferedReader br = new BufferedReader(new InputStreamReader(myFile, "CP1251"));

            while (br.ready()) {
                System.out.print((char) br.read());
            }

            myFile.close();
            br.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}