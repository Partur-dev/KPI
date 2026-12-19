package dev.partur.task10;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InaccessibleObjectException;
import java.util.Locale;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class App {
    // Config must be read before the first logger exists, or that logger misses the package level.
    static {
        try (InputStream config = App.class.getResourceAsStream("/logging.properties")) {
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static final Logger LOG = Logger.getLogger(App.class.getName());
    static final String DEFAULT_REPLACEMENT = "Changed by reflection";

    public static void main(String[] args) {
        LOG.info("Application started");
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println(Messages.get("menu.main"));
            System.out.print("> ");
            if (!input.hasNextLine()) {
                break;
            }
            String command = input.nextLine().trim();
            LOG.fine(() -> "Main menu command: " + command);
            switch (command) {
                case "1" -> reflection(input);
                case "2" -> new BookController(new BookModel(BookData.BOOKS), new BookView()).run(input);
                case "3" -> chooseLanguage(input);
                case "0" -> {
                    LOG.info("Application finished");
                    return;
                }
                default -> {
                    LOG.info(() -> "Unknown main menu command: " + command);
                    System.out.println(Messages.get("error.command"));
                }
            }
        }
    }

    private static void reflection(Scanner input) {
        String replacement = ask(input, Messages.get("reflection.replacement", DEFAULT_REPLACEMENT));
        if (replacement.isEmpty()) {
            replacement = DEFAULT_REPLACEMENT;
        }

        String literal = "Hello, World!";
        System.out.println(Messages.get("reflection.literal"));
        change(literal, replacement);
        // The literal is interned: every "Hello, World!" in the program is the same object.
        System.out.println(Messages.get("reflection.interned", "Hello, World!"));

        String typed = ask(input, Messages.get("reflection.input"));
        System.out.println(Messages.get("reflection.typed"));
        change(typed, replacement);
    }

    private static void change(String target, String replacement) {
        System.out.println(Messages.get("reflection.before", target));
        try {
            StringReflection.replace(target, replacement);
            LOG.info(() -> "String changed via reflection to: " + replacement);
        } catch (ReflectiveOperationException | InaccessibleObjectException e) {
            LOG.log(Level.SEVERE, "Reflection failed", e);
            System.out.println(Messages.get("reflection.failed"));
        }
        System.out.println(Messages.get("reflection.after", target));
    }

    private static void chooseLanguage(Scanner input) {
        System.out.println(Messages.get("language.menu"));
        try {
            Locale locale = Messages.LOCALES.get(Integer.parseInt(ask(input, "> ")) - 1);
            Messages.setLocale(locale);
            LOG.info(() -> "Language changed to " + locale);
            System.out.println(Messages.get("language.changed"));
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            LOG.info("Invalid language choice");
            System.out.println(Messages.get("error.command"));
        }
    }

    private static String ask(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }
}
