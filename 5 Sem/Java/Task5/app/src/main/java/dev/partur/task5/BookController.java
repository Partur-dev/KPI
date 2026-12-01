package dev.partur.task5;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class BookController {
    private BookModel model;
    private final BookView view;
    private final BookStorage storage = new BookStorage();

    public BookController(BookModel model, BookView view) {
        this.model = model;
        this.view = view;
    }

    public void run(Scanner input) {
        view.printBooks("Вихідний масив книг:", model.getBooks());

        while (true) {
            view.printMenu();
            if (!input.hasNextLine()) {
                return;
            }
            switch (input.nextLine().trim()) {
                case "1" -> {
                    String author = ask(input, "Автор: ");
                    view.printBooks("Книги автора «" + author + "»:", model.byAuthor(author));
                }
                case "2" -> {
                    String publisher = ask(input, "Видавництво: ");
                    view.printBooks("Книги видавництва «" + publisher + "»:", model.byPublisher(publisher));
                }
                case "3" -> {
                    try {
                        int year = Integer.parseInt(ask(input, "Рік: "));
                        view.printBooks("Книги, видані після " + year + " року:", model.publishedAfter(year));
                    } catch (NumberFormatException e) {
                        view.printMessage("Рік має бути цілим числом.");
                    }
                }
                case "4" -> view.printBooks("Книги, відсортовані за видавництвами:", model.sortedByPublisher());
                case "5" -> {
                    File file = new File(ask(input, "Шлях до файлу для збереження: "));
                    try {
                        storage.save(model.getBooks(), file);
                        view.printMessage("Збережено у " + file.getAbsolutePath());
                    } catch (IOException e) {
                        view.printMessage("Не вдалося зберегти: " + e.getMessage());
                    }
                }
                case "6" -> {
                    File file = new File(ask(input, "Шлях до файлу для читання: "));
                    try {
                        model = new BookModel(storage.load(file));
                        view.printBooks("Прочитано з " + file.getAbsolutePath() + ":", model.getBooks());
                    } catch (IOException | ClassNotFoundException e) {
                        view.printMessage("Не вдалося прочитати: " + e.getMessage());
                    }
                }
                case "0" -> {
                    return;
                }
                default -> view.printMessage("Невідома команда.");
            }
        }
    }

    private String ask(Scanner input, String prompt) {
        view.printPrompt(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }
}
