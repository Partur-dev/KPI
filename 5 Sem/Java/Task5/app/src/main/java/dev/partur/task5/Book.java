package dev.partur.task5;

import java.io.Serializable;

public record Book(String title, String author, String publisher, int year, int pages, double price)
                implements Serializable {
}
