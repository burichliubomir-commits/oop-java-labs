package L02;

import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЧАСТИНА 1: Робота з класом String ===");

        String s = "";
        String s1 = new String();
        String s2;

        char[] uniCharArray = {
                'Н', 'Л', 'Т', 'У', ' ', 'У', 'к', 'р', 'а', 'ї', 'н', 'и', ',', ' ',
                'І', 'К', 'Н', 'І', 'Т', ',', ' ',
                'І', 'П', 'З', '-', '2', '1', ',', ' ',
                'І', 'н', 'ж', 'е', 'н', 'е', 'р', 'і', 'я', ' ',
                'п', 'р', 'о', 'г', 'р', 'а', 'м', 'н', 'о', 'г', 'о', ' ',
                'з', 'а', 'б', 'е', 'з', 'п', 'е', 'ч', 'е', 'н', 'н', 'я'
        };

        System.out.println("1. Символьний масив створено (довжина: " + uniCharArray.length + ")");

        String fullString = new String(uniCharArray);
        String specialty = ", Інженерія програмного забезпечення";
        String str1 = fullString.replace(specialty, "");
        System.out.println("2. Рядок 1 (без спеціальності): " + str1);

        String str2 = "";
        for (int i = str1.length() - 1; i >= 0; i--) {
            str2 += str1.charAt(i);
        }

        System.out.println("3. Рядок 2 (дзеркальний): " + str2);

        String str3 = str1.toUpperCase();
        System.out.println("4. Рядок 3 (всі великі): " + str3);
        System.out.println("   equals: " + str1.equals(str3));
        System.out.println("   equalsIgnoreCase: " + str1.equalsIgnoreCase(str3));

        String targetInstitute = "ІКНІТ";
        int instStart = str1.indexOf(targetInstitute);
        String institute = str1.substring(instStart, instStart + targetInstitute.length());
        System.out.println("5. Назва інституту: " + institute);

        String str4 = str1.concat(str3);
        System.out.println("6. Рядок 4 (об'єднання 1 і 3): " + str4);

        char searchChar = 'І';
        int firstIndex = str1.indexOf(searchChar);
        int lastIndex = str1.lastIndexOf(searchChar);
        System.out.println("7. Перше входження '" + searchChar + "': " + firstIndex);
        System.out.println("   Останнє входження '" + searchChar + "': " + lastIndex);

        System.out.println("\n=== ЧАСТИНА 2: Робота з класом StringBuffer ===");

        StringBuffer sb = new StringBuffer("Бурич Любомир Миколайович 29 Травня 2008");
        System.out.println("8. Початковий StringBuffer: " + sb);

        String dateToDel = "29 Травня ";
        int startDel = sb.indexOf(dateToDel);
        sb.delete(startDel, startDel + dateToDel.length());
        System.out.println("9. Після вилучення дня і місяця: " + sb);

        sb.append(" м.Львів");
        System.out.println("10. Після додавання місця народження: " + sb);

        int yearEnd = sb.indexOf("2008") + "2008".length();
        sb.insert(yearEnd, " чоловіча");
        System.out.println("11. Після вставки статі: " + sb);

        int lengthInChars = sb.length();
        int lengthInBytes = sb.toString().getBytes(StandardCharsets.UTF_8).length;
        System.out.println("12. Довжина у символах: " + lengthInChars);
        System.out.println("    Довжина у байтах (UTF-8): " + lengthInBytes);

        int yearIndex = sb.indexOf("2008");
        sb.setLength(yearIndex - 1);
        System.out.println("13. Скорочений рядок (лише ПІБ): " + sb);

        int firstSpace = sb.indexOf(" ");
        sb.delete(firstSpace, sb.length());
        sb.reverse();
        System.out.println("14. Дзеркальне прізвище: " + sb);
    }
}
