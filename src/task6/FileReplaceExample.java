package task6;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileReplaceExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАМЕНА СОДЕРЖИМОГО ФАЙЛА ===");
        System.out.println("Введите новый текст для файла 'data.txt':");
        System.out.println("(Для завершения введите 'готово' на отдельной строке)");

        StringBuilder newText = new StringBuilder();
        String line;

        while (true) {
            line = scanner.nextLine();
            if (line.equalsIgnoreCase("готово")) {
                break;
            }
            newText.append(line).append("\n");
        }

        try (FileWriter writer = new FileWriter("data.txt", false)) {
            writer.write(newText.toString());
            writer.flush();
            System.out.println("✅ Содержимое файла успешно заменено!");
        } catch (IOException ex) {
            System.out.println("❌ Ошибка записи в файл: " + ex.getMessage());
        }

        scanner.close();
    }
}