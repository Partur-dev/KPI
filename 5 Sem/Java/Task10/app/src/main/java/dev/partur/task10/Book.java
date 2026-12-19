package dev.partur.task10;

import java.io.Serializable;

public record Book(String title, String author, String publisher, int year, int pages, double price)
        implements Serializable {
}
