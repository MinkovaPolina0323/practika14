package task5;

import java.io.FileReader;
import java.io.IOException;

public class FileReadExample {
    public static void main(String[] args) {
        System.out.println("=== ЧТЕНИЕ ИЗ ФАЙЛА ===");
        System.out.println("Содержимое файла 'data.txt':");
        System.out.println("=" .repeat(50));

        try (FileReader reader = new FileReader("data.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (IOException ex) {
            System.out.println("❌ Ошибка чтения файла: " + ex.getMessage());
            System.out.println("ℹ️  Сначала выполните задание 4 для создания файла");
        }

        System.out.println("\n" + "=" .repeat(50));
    }
}