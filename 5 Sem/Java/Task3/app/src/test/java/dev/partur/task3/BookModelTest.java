package dev.partur.task3;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BookModelTest {
    private static final Book KOBZAR = new Book("Кобзар", "Тарас Шевченко", "Фоліо", 2018, 704, 450);
    private static final Book HAIDAMAKY = new Book("Гайдамаки", "Тарас Шевченко", "Знання", 2015, 160, 120);
    private static final Book INTERNAT = new Book("Інтернат", "Сергій Жадан", "Meridian Czernowitz", 2017, 336, 260);
    private static final Book ZAKHAR = new Book("Захар Беркут", "Іван Франко", "Віват", 2019, 256, 210);
    private static final Book MARUSIA = new Book("Маруся Чурай", "Ліна Костенко", "А-ба-ба-га-ла-ма-га", 2022, 224,
            280);

    private final BookModel model = new BookModel(new Book[] { KOBZAR, HAIDAMAKY, INTERNAT, ZAKHAR, MARUSIA });

    @Test
    void findsBooksByAuthor() {
        assertArrayEquals(new Book[] { KOBZAR, HAIDAMAKY }, model.byAuthor("Тарас Шевченко"));
    }

    @Test
    void findsBooksByPublisher() {
        assertArrayEquals(new Book[] { ZAKHAR }, model.byPublisher("Віват"));
    }

    @Test
    void findsBooksPublishedStrictlyAfterYear() {
        assertArrayEquals(new Book[] { ZAKHAR, MARUSIA }, model.publishedAfter(2018));
    }

    @Test
    void returnsEmptyArrayWhenNothingFound() {
        assertEquals(0, model.byAuthor("Іван Котляревський").length);
        assertEquals(0, model.byPublisher("Ранок").length);
        assertEquals(0, model.publishedAfter(2022).length);
    }

    @Test
    void sortsByPublisherInUkrainianAlphabeticalOrder() {
        // lat before ukr
        assertArrayEquals(new Book[] { INTERNAT, MARUSIA, ZAKHAR, HAIDAMAKY, KOBZAR }, model.sortedByPublisher());
    }

    @Test
    void sortingDoesNotChangeOriginalOrder() {
        Book[] before = model.getBooks();
        model.sortedByPublisher();
        assertArrayEquals(before, model.getBooks());
    }

    @Test
    void preparedDataHasAtLeastTenBooks() {
        assertTrue(BookData.BOOKS.length >= 10);
        assertTrue(Arrays.stream(BookData.BOOKS).noneMatch(b -> b.author().equals("Іван Котляревський")),
                "одне з пошукових значень має бути відсутнім, щоб показати 'нічого не знайдено'");
    }
}
