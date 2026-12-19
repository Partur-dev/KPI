package dev.partur.task10;

public class BookView {
    private static final String ROW = "%-34s %-22s %-24s %4s %5s %8s%n";

    public void printBooks(String header, Book[] books) {
        System.out.println();
        System.out.println(header);
        if (books.length == 0) {
            System.out.println(Messages.get("books.none"));
            return;
        }
        System.out.printf(ROW, Messages.get("col.title"), Messages.get("col.author"), Messages.get("col.publisher"),
                Messages.get("col.year"), Messages.get("col.pages"), Messages.get("col.price"));
        for (Book book : books) {
            System.out.printf(ROW, book.title(), book.author(), book.publisher(),
                    book.year(), book.pages(), String.format(Messages.getLocale(), "%.2f", book.price()));
        }
    }

    public void printMenu() {
        System.out.println(Messages.get("menu.books"));
        System.out.print("> ");
    }

    public void printPrompt(String prompt) {
        System.out.print(prompt);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
