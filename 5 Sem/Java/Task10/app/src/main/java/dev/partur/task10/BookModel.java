package dev.partur.task10;

import java.text.Collator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.logging.Logger;

public class BookModel {
    private static final Logger LOG = Logger.getLogger(BookModel.class.getName());

    public static final Comparator<Book> BY_PUBLISHER = Comparator.comparing(Book::publisher,
            Collator.getInstance(Locale.of("uk")));

    private final Book[] books;

    public BookModel(Book[] books) {
        this.books = books.clone();
    }

    public Book[] getBooks() {
        return books.clone();
    }

    public Book[] byAuthor(String author) {
        return filter(book -> book.author().equals(author));
    }

    public Book[] byPublisher(String publisher) {
        return filter(book -> book.publisher().equals(publisher));
    }

    public Book[] publishedAfter(int year) {
        return filter(book -> book.year() > year);
    }

    public Book[] sortedByPublisher() {
        Book[] sorted = books.clone();
        Arrays.sort(sorted, BY_PUBLISHER);
        return sorted;
    }

    private Book[] filter(Predicate<Book> condition) {
        // FINER is below the logger's FINE level: this never reaches any handler.
        LOG.finer(() -> "Filtering " + books.length + " books");
        return Arrays.stream(books).filter(condition).toArray(Book[]::new);
    }
}
