package dev.partur.task10;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BookController {
    private static final Logger LOG = Logger.getLogger(BookController.class.getName());

    private BookModel model;
    private final BookView view;
    private final BookStorage storage = new BookStorage();

    public BookController(BookModel model, BookView view) {
        this.model = model;
        this.view = view;
    }

    public void run(Scanner input) {
        LOG.info("Books menu opened");
        view.printBooks(Messages.get("books.all"), model.getBooks());

        while (true) {
            view.printMenu();
            if (!input.hasNextLine()) {
                return;
            }
            String command = input.nextLine().trim();
            LOG.fine(() -> "Books menu command: " + command);
            switch (command) {
                case "1" -> {
                    String author = ask(input, Messages.get("ask.author"));
                    show(Messages.get("books.byAuthor", author), model.byAuthor(author));
                }
                case "2" -> {
                    String publisher = ask(input, Messages.get("ask.publisher"));
                    show(Messages.get("books.byPublisher", publisher), model.byPublisher(publisher));
                }
                case "3" -> {
                    String text = ask(input, Messages.get("ask.year"));
                    try {
                        int year = Integer.parseInt(text);
                        show(Messages.get("books.after", year), model.publishedAfter(year));
                    } catch (NumberFormatException e) {
                        LOG.warning(() -> "Year is not a number: '" + text + "'");
                        view.printMessage(Messages.get("error.year"));
                    }
                }
                case "4" -> show(Messages.get("books.sorted"), model.sortedByPublisher());
                case "5" -> {
                    File file = new File(ask(input, Messages.get("ask.saveFile")));
                    try {
                        storage.save(model.getBooks(), file);
                        LOG.info(() -> "Saved " + model.getBooks().length + " books to " + file.getAbsolutePath());
                        view.printMessage(Messages.get("books.saved", file.getAbsolutePath()));
                    } catch (IOException e) {
                        LOG.log(Level.SEVERE, "Cannot save books to " + file.getAbsolutePath(), e);
                        view.printMessage(Messages.get("error.save", e.getMessage()));
                    }
                }
                case "6" -> {
                    File file = new File(ask(input, Messages.get("ask.loadFile")));
                    try {
                        model = new BookModel(storage.load(file));
                        LOG.info(() -> "Loaded " + model.getBooks().length + " books from " + file.getAbsolutePath());
                        view.printBooks(Messages.get("books.loaded", file.getAbsolutePath()), model.getBooks());
                    } catch (IOException | ClassNotFoundException e) {
                        LOG.log(Level.SEVERE, "Cannot load books from " + file.getAbsolutePath(), e);
                        view.printMessage(Messages.get("error.load", e.getMessage()));
                    }
                }
                case "0" -> {
                    LOG.info("Books menu closed");
                    return;
                }
                default -> {
                    LOG.info(() -> "Unknown books menu command: " + command);
                    view.printMessage(Messages.get("error.command"));
                }
            }
        }
    }

    private void show(String header, Book[] books) {
        LOG.fine(() -> header + " -> " + books.length + " book(s)");
        view.printBooks(header, books);
    }

    private String ask(Scanner input, String prompt) {
        view.printPrompt(prompt);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }
}
