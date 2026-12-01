package dev.partur.task3;

import java.text.Collator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.function.Predicate;

public class BookModel {
    // compareTo is based on unicode value
    // so we should use locale-sensitive Collator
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
        return Arrays.stream(books).filter(condition).toArray(Book[]::new);
    }
}
