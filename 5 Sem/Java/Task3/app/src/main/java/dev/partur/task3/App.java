package dev.partur.task3;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BookController controller = new BookController(new BookModel(BookData.BOOKS), new BookView());
        controller.run(new Scanner(System.in));
    }
}
