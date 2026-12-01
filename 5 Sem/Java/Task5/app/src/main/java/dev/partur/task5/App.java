package dev.partur.task5;

import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class App {
    private static final String DEFAULT_URL = "https://www.python.org/";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("""

                    1. Рядок з найбільшою кількістю слів у файлі
                    2. Книги (Task 3 + збереження у файл)
                    3. Шифрування / дешифрування тексту
                    4. Частота тегів на сторінці
                    0. Вихід""");
            System.out.print("> ");
            if (!input.hasNextLine()) {
                return;
            }
            switch (input.nextLine().trim()) {
                case "1" -> longestLine(input);
                case "2" -> new BookController(new BookModel(BookData.BOOKS), new BookView()).run(input);
                case "3" -> cipher(input);
                case "4" -> tags(input);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Невідома команда.");
            }
        }
    }

    private static void longestLine(Scanner input) {
        String path = ask(input, "Шлях до файлу: ");
        try {
            LongestLine.withMostWords(path).ifPresentOrElse(
                    line -> System.out.println("Слів: " + LongestLine.countWords(line) + "\n" + line),
                    () -> System.out.println("Файл порожній."));
        } catch (IOException e) {
            System.out.println("Не вдалося прочитати файл: " + e.getMessage());
        }
    }

    private static void cipher(Scanner input) {
        String key = ask(input, "Ключовий символ: ");
        if (key.isEmpty()) {
            System.out.println("Ключ не може бути порожнім.");
            return;
        }
        String text = ask(input, "Текст: ");
        String encrypted = CaesarCipher.encrypt(text, key.charAt(0));
        System.out.println("Зашифровано: " + encrypted);
        System.out.println("Розшифровано: " + CaesarCipher.decrypt(encrypted, key.charAt(0)));
    }

    private static void tags(Scanner input) {
        String url = ask(input, "URL (Enter — " + DEFAULT_URL + "): ");
        if (url.isEmpty()) {
            url = DEFAULT_URL;
        }
        try {
            Map<String, Integer> counts = TagCounter.count(TagCounter.fetch(url));
            System.out.println("\nЗа назвою тегу:");
            counts.forEach((tag, n) -> System.out.printf("%-12s %d%n", tag, n));
            System.out.println("\nЗа частотою:");
            TagCounter.byFrequency(counts).forEach(e -> System.out.printf("%-12s %d%n", e.getKey(), e.getValue()));
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не вдалося завантажити сторінку: " + e.getMessage());
        }
    }

    private static String ask(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }
}
