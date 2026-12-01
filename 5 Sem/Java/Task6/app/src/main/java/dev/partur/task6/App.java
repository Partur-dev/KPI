package dev.partur.task6;

import java.util.Scanner;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) {
        Translator translator = new Translator();
        fill(translator);
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("""

                    1. Перекласти фразу
                    2. Додати слово до словника
                    3. Показати словник
                    0. Вихід""");
            System.out.print("> ");
            if (!input.hasNextLine()) {
                return;
            }
            switch (input.nextLine().trim()) {
                case "1" -> System.out.println(translator.translate(ask(input, "Фраза англійською: ")));
                case "2" -> {
                    try {
                        translator.addWord(ask(input, "Англійською: "), ask(input, "Українською: "));
                        System.out.println("Додано.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Помилка: " + e.getMessage());
                    }
                }
                case "3" -> new TreeMap<>(translator.getDictionary())
                        .forEach((en, uk) -> System.out.printf("%-10s %s%n", en, uk));
                case "0" -> {
                    return;
                }
                default -> System.out.println("Невідома команда.");
            }
        }
    }

    private static void fill(Translator translator) {
        String[][] words = {
                {"i", "я"}, {"you", "ти"}, {"we", "ми"}, {"love", "люблю"}, {"like", "люблю"},
                {"java", "Java"}, {"cat", "кіт"}, {"dog", "пес"}, {"the", "цей"}, {"is", "є"},
                {"a", "один"}, {"hello", "привіт"}, {"world", "світ"}, {"good", "добрий"},
                {"morning", "ранок"}, {"my", "мій"}, {"friend", "друг"}, {"read", "читаю"},
                {"book", "книга"}, {"books", "книги"}, {"and", "і"}, {"big", "великий"},
        };
        for (String[] pair : words) {
            translator.addWord(pair[0], pair[1]);
        }
    }

    private static String ask(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine() : "";
    }
}
