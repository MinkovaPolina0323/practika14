package task7;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileAppendExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ДОБАВЛЕНИЕ ТЕКСТА В КОНЕЦ ФАЙЛА ===");
        System.out.println("Введите текст для добавления в файл 'data.txt':");
        System.out.println("(Для завершения введите 'стоп' на отдельной строке)");

        StringBuilder additionalText = new StringBuilder();
        String line;

        while (true) {
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("стоп")) {
                break;
            }
            additionalText.append(line).append("\n");
        }

        try (FileWriter writer = new FileWriter("data.txt", true)) {
            // Добавляем разделитель если файл не пустой
            writer.write("\n" + additionalText.toString());
            writer.flush();
            System.out.println("✅ Текст успешно добавлен в конец файла!");
        } catch (IOException ex) {
            System.out.println("❌ Ошибка записи в файл: " + ex.getMessage());
        }

        scanner.close();
    }
}