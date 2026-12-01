package dev.partur.task3;

import java.util.Random;
import java.util.Scanner;

public class BookController {
    private final BookModel model;
    private final BookView view;
    private final Random random = new Random();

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
                    String author = pick(BookData.AUTHORS);
                    view.printBooks("Книги автора «" + author + "»:", model.byAuthor(author));
                }
                case "2" -> {
                    String publisher = pick(BookData.PUBLISHERS);
                    view.printBooks("Книги видавництва «" + publisher + "»:", model.byPublisher(publisher));
                }
                case "3" -> {
                    int year = BookData.YEARS[random.nextInt(BookData.YEARS.length)];
                    view.printBooks("Книги, видані після " + year + " року:", model.publishedAfter(year));
                }
                case "4" -> view.printBooks("Книги, відсортовані за видавництвами:", model.sortedByPublisher());
                case "0" -> {
                    return;
                }
                default -> view.printMessage("Невідома команда.");
            }
        }
    }

    private String pick(String[] values) {
        return values[random.nextInt(values.length)];
    }
}
