package L08;

import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        try {
            String myKey = "Бурич Любомир Миколайович";
            int index = 0;
            int x;

            // Запис початкового тексту
            Writer init = new FileWriter("f1.txt");
            init.write("Прикладні програми можуть мати загальний інформаційний характер " +
                    "для створення тих чи інших документів, чи бути орієнтовані на автоматизацію " +
                    "конкретних видів діяльності - системи автоматизованого проектування (САПР) " +
                    "у різних галузях господарства.");
            init.flush();
            init.close();

            // Кодування
            Reader input = new FileReader("f1.txt");
            Writer output = new FileWriter("f2.txt");

            while (input.ready()) {
                x = myKey.charAt(index);
                index++;
                if (index == myKey.length()) {
                    index = 0;
                }
               ; output.write(input.read() ^ x);
            }
            input.close();
            output.flush();
            output.close();

            // Розкодування
            Reader input2 = new FileReader("f2.txt");
            Writer output2 = new FileWriter("f3.txt");
            index = 0;

            while (input2.ready()) {
                x = myKey.charAt(index);
                index++;
                if (index == myKey.length()) {
                    index = 0;
                }
                output2.write(input2.read() ^ x);
            }
            input2.close();
            output2.flush();
            output2.close();

            System.out.println("Готово!");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}