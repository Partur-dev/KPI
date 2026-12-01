package dev.partur.task5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class BookStorageTest {
    @TempDir
    File dir;

    private final BookStorage storage = new BookStorage();

    @Test
    void savedBooksAreReadBackEqual() throws Exception {
        File file = new File(dir, "nested/folder/books.dat");

        storage.save(BookData.BOOKS, file);

        assertArrayEquals(BookData.BOOKS, storage.load(file));
    }

    @Test
    void loadingMissingFileThrows() {
        assertThrows(FileNotFoundException.class, () -> storage.load(new File(dir, "missing.dat")));
    }

    @Test
    void loadingFileWithOtherObjectThrows() throws IOException {
        File file = new File(dir, "string.dat");
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject("не книги");
        }

        assertThrows(InvalidObjectException.class, () -> storage.load(file));
    }

    @Test
    void loadingNonSerializedFileThrows() throws IOException {
        File file = new File(dir, "text.txt");
        try (Writer writer = new FileWriter(file)) {
            writer.write("просто текст");
        }

        assertThrows(StreamCorruptedException.class, () -> storage.load(file));
    }
}
