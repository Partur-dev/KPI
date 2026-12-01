package dev.partur.task5;

public class BookView {
    private static final String ROW = "%-34s %-22s %-24s %4s %5s %8s%n";

    public void printBooks(String header, Book[] books) {
        System.out.println();
        System.out.println(header);
        if (books.length == 0) {
            System.out.println("Нічого не знайдено.");
            return;
        }
        System.out.printf(ROW, "Назва", "Автор", "Видавництво", "Рік", "Стор.", "Ціна");
        for (Book book : books) {
            System.out.printf(ROW, book.title(), book.author(), book.publisher(),
                    book.year(), book.pages(), String.format("%.2f", book.price()));
        }
    }

    public void printMenu() {
        System.out.println("""

                1. Книги автора
                2. Книги видавництва
                3. Книги, видані після року
                4. Відсортувати книги за видавництвами
                5. Зберегти книги у файл
                6. Прочитати книги з файлу
                0. Назад""");
        System.out.print("> ");
    }

    public void printPrompt(String prompt) {
        System.out.print(prompt);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
