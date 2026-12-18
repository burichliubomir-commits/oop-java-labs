package L07;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> disciplineCatalog = new ArrayList<String>(20);

        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
            String discipline = null;
            String building = null;
            String mode = null;

            System.out.println("=== Каталог навчальних дисциплін та корпусів (ArrayList) ===");

            // Заповнення початковими даними
            disciplineCatalog.add("Програмування");
            disciplineCatalog.add("Корпус 1");

            disciplineCatalog.add("Вища математика");
            disciplineCatalog.add("Корпус 2");

            disciplineCatalog.add("Фізика");
            disciplineCatalog.add("Корпус 1");

            disciplineCatalog.add("Бази даних");
            disciplineCatalog.add("Корпус 3");

            disciplineCatalog.add("Веб-дизайн");
            disciplineCatalog.add("Корпус 4");

            disciplineCatalog.add("Алгоритми та структури даних");
            disciplineCatalog.add("Корпус 1");

            disciplineCatalog.add("Операційні системи");
            disciplineCatalog.add("Корпус 3");

            disciplineCatalog.add("Комп'ютерні мережі");
            disciplineCatalog.add("Корпус 2");

            disciplineCatalog.add("ООП");
            disciplineCatalog.add("Корпус 1");

            disciplineCatalog.add("Іноземна мова");
            disciplineCatalog.add("Корпус 5");

            // Перевірка наявності елементів та виведення кількості дисциплін (size() / 2)
            if (!disciplineCatalog.isEmpty()) {
                System.out.println("Кількість дисциплін у каталозі = " + (disciplineCatalog.size() / 2) + "\n");
            }

            // Головне меню програми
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
                        System.out.println("Для пошуку корпусу введіть назву дисципліни:");
                        discipline = br.readLine();

                        if (disciplineCatalog.contains(discipline)) {
                            int index = disciplineCatalog.indexOf(discipline);
                            building = disciplineCatalog.get(index + 1);
                            System.out.println("Дисципліна: " + discipline + " | " + building);
                        } else {
                            System.out.println("Вибачте, такої дисципліни немає в каталозі.");
                        }
                        break;

                    case "2":
                        System.out.println("\n--- Режим додавання ---");
                        System.out.println("Введіть назву дисципліни:");
                        discipline = br.readLine();
                        System.out.println("Введіть номер корпусу:");
                        building = br.readLine();

                        disciplineCatalog.add(discipline);
                        disciplineCatalog.add(building);
                        System.out.println("Дані успішно внесені до каталогу!");
                        break;

                    case "3":
                        System.out.println("\n--- Режим вилучення ---");
                        System.out.println("Введіть назву дисципліни для вилучення:");
                        discipline = br.readLine();

                        if (disciplineCatalog.contains(discipline)) {
                            int index = disciplineCatalog.indexOf(discipline);
                            String removedBuilding = disciplineCatalog.get(index + 1);

                            disciplineCatalog.remove(index);
                            disciplineCatalog.remove(index);

                            System.out.println("Дисципліна: " + discipline + " (" + removedBuilding + ") — Вилучено з каталогу");
                        } else {
                            System.out.println("Вибачте, такої дисципліни немає в каталозі.");
                        }
                        break;

                    case "0":
                        System.out.println("Завершення роботи програми...");
                        break;

                    default:
                        System.out.println("\n[ПОМИЛКА] Некоректний режим! Введіть цифру від 0 до 3.");
                        break;
                }

            } while (!mode.equals("0"));

            System.out.println("Роботу програми завершено.");

        } catch (Exception e) {
            System.out.println("Виникла помилка: " + e.getMessage());
        }
    }
}