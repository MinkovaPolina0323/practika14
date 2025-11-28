package task4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriteExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАПИСЬ В ФАЙЛ ===");
        System.out.println("Введите текст для записи в файл 'data.txt':");
        System.out.println("(Для завершения введите 'конец' на отдельной строке)");

        StringBuilder text = new StringBuilder();
        String line;

        while (true) {
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("конец")) {
                break;
            }
            text.append(line).append("\n");
        }

        try (FileWriter writer = new FileWriter("data.txt", false)) {
            writer.write(text.toString());
            writer.flush();
            System.out.println("✅ Текст успешно записан в файл 'data.txt'");
        } catch (IOException ex) {
            System.out.println("❌ Ошибка записи в файл: " + ex.getMessage());
        }

        scanner.close();
    }
}