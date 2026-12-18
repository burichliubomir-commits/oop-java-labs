package L08.P4;

import java.io.*;

public class Outputchar {
    public static void main(String[] args) throws Exception {
        try {
            FileWriter myFile = new FileWriter("fl.txt", true);
            BufferedWriter bw = new BufferedWriter(myFile);

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));

            String s = br.readLine();
            bw.write(s);
            bw.flush();
            bw.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}