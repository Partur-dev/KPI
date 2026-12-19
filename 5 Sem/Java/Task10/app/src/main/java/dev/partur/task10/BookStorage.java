package dev.partur.task10;

import java.io.*;
import java.util.logging.Logger;

public class BookStorage {
    private static final Logger LOG = Logger.getLogger(BookStorage.class.getName());

    public void save(Book[] books, File file) throws IOException {
        LOG.fine(() -> "Writing " + file);
        File parent = file.getAbsoluteFile().getParentFile();
        if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
            throw new IOException("Не вдалося створити теку " + parent);
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
            out.writeObject(books);
        }
    }

    public Book[] load(File file) throws IOException, ClassNotFoundException {
        LOG.fine(() -> "Reading " + file);
        try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            if (!(in.readObject() instanceof Book[] books)) {
                throw new InvalidObjectException("Файл не містить набору книг: " + file);
            }
            return books;
        }
    }
}
