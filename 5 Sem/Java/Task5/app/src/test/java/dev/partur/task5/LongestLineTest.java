package dev.partur.task5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class LongestLineTest {
    @TempDir
    Path dir;

    private String file(String content) throws IOException {
        return Files.writeString(dir.resolve("text.txt"), content).toString();
    }

    @Test
    void findsLineWithMostWords() throws IOException {
        String path = file("один два\nоце рядок з п'ятьма словами\n\n   три   слова   тут  \n");

        assertEquals(Optional.of("оце рядок з п'ятьма словами"), LongestLine.withMostWords(path));
    }

    @Test
    void firstLineWinsOnTie() throws IOException {
        assertEquals(Optional.of("a b"), LongestLine.withMostWords(file("a b\nc d\n")));
    }

    @Test
    void emptyFileHasNoLine() throws IOException {
        assertEquals(Optional.empty(), LongestLine.withMostWords(file("")));
    }

    @Test
    void countsWordsSeparatedByAnyWhitespace() {
        assertEquals(0, LongestLine.countWords("   "));
        assertEquals(3, LongestLine.countWords("  a\tb   c "));
    }
}
