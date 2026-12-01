package dev.partur.task5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

public final class LongestLine {
    private LongestLine() {
    }

    public static Optional<String> withMostWords(String path) throws IOException {
        String best = null;
        int bestCount = -1;

        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int count = countWords(line);
                if (count > bestCount) {
                    best = line;
                    bestCount = count;
                }
            }
        }

        return Optional.ofNullable(best);
    }

    public static int countWords(String line) {
        return line.isBlank() ? 0 : line.strip().split("\\s+").length;
    }
}
