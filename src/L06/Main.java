package L06;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> disciplineCatalog = new HashMap<String, String>();

        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
            String discipline = null;
            String building = null;
            String mode = null;

            System.out.println("=== Каталог навчальних дисциплін та корпусів ===");

            disciplineCatalog.put("Програмування", "Корпус 1");
            disciplineCatalog.put("Вища математика", "Корпус 2");
            disciplineCatalog.put("Фізика", "Корпус 1");
            disciplineCatalog.put("Бази даних", "Корпус 3");
            disciplineCatalog.put("Веб-дизайн", "Корпус 4");
            disciplineCatalog.put("Алгоритми та структури даних", "Корпус 1");
            disciplineCatalog.put("Операційні системи", "Корпус 3");
            disciplineCatalog.put("Комп'ютерні мережі", "Корпус 2");
            disciplineCatalog.put("ООП", "Корпус 1");
            disciplineCatalog.put("Іноземна мова", "Корпус 5");

            if (!disciplineCatalog.isEmpty()) {
                System.out.println("Кількість дисциплін у каталозі = " + disciplineCatalog.size() + "\n");
            }

            do {
                System.out.println("----------------------------------------");
                System.out.println("0 — Режим виходу з програми");
                System.out.println("1 — Режим пошуку корпусу за назвою дисципліни");
                System.out.println("2 — Режим занесення нової дисципліни у каталог");
                System.out.println("3 — Режим вилучення дисципліни з каталогу");
                System.out.print("Вкажіть номер режиму роботи програми (0-3): ");
                mode = br.readLine();

                if (mode == null) break;

                switch (mode) {
                    case "1":
                        System.out.println("\n--- Режим пошуку ---");
                        System.out.println("Введіть назву дисципліни:");
                        discipline = br.readLine();
                        if (disciplineCatalog.containsKey(discipline)) {
                            System.out.println("Дисципліна: " + discipline + " | " + disciplineCatalog.get(discipline));
                        } else {
                            System.out.println("Вибачте, такої дисципліни немає в каталозі.");
                        }
                        break;

                    case "2":
                        System.out.println("\n--- Режим додавання/оновлення ---");
                        System.out.println("Введіть назву дисципліни:");
                        discipline = br.readLine();
                        System.out.println("Введіть номер корпусу:");
                        building = br.readLine();
                        disciplineCatalog.put(discipline, building);
                        System.out.println("Дані успішно внесені!");
                        break;

                    case "3":
                        System.out.println("\n--- Режим вилучення ---");
                        System.out.println("Введіть назву дисципліни:");
                        discipline = br.readLine();
                        if (disciplineCatalog.containsKey(discipline)) {
                            System.out.println("Дисципліна: " + discipline + " (" + disciplineCatalog.get(discipline) + ") — Вилучено з каталогу");
                            disciplineCatalog.remove(discipline);
                        } else {
                            System.out.println("Вибачте, такої дисципліни немає в каталозі.");
                        }
                        break;

                    case "0":
                        System.out.println("Завершення роботи...");
                        break;

                    default:
                        System.out.println("\n[ПОМИЛКА] Некоректний режим! Введіть цифру від 0 до 3.");
                        break;
                }

            } while (!mode.equals("0"));

            System.out.println("Роботу програми завершено.");

        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}