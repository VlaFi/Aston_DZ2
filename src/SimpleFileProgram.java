import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

class FileException extends Exception {
    public FileException(String message) {
        super(message);
    }
}

public class SimpleFileProgram {

    static void writeFile(String fileName, String text) throws FileException {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(text);
        } catch (IOException e) {
            throw new FileException("Ошибка записи: " + e.getMessage());
        }
    }

    static String readFile(String fileName) throws FileException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
                content.append(System.lineSeparator());
            }
            return content.toString();
        } catch (IOException e) {
            throw new FileException("Ошибка чтения: " + e.getMessage());
        }
    }

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("=== Простая программа работы с файлами ===");

        try {
            System.out.print("Введите текст для записи в файл: ");
            String userText = scanner.nextLine();

            System.out.print("Введите имя файла для записи: ");
            String fileName = scanner.nextLine();

            writeFile(fileName, userText);
            System.out.println("Текст успешно записан в файл '" + fileName + "'");

        } catch (FileException e) {
            System.out.println("Ошибка при записи: " + e.getMessage());
        }

        try {
            System.out.print("Введите имя файла для чтения: ");
            String fileName = scanner.nextLine();

            String content = readFile(fileName);
            System.out.println("Содержимое файла '" + fileName + "':");
            System.out.println(content);

        } catch (FileException e) {
            System.out.println("Ошибка при чтении: " + e.getMessage());
        }

        scanner.close();
    }
}