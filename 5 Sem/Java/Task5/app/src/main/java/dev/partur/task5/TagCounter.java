package dev.partur.task5;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TagCounter {
    private static final Pattern OPENING_TAG = Pattern.compile("<([a-zA-Z][a-zA-Z0-9-]*)");
    private static final Pattern COMMENT = Pattern.compile("<!--.*?-->", Pattern.DOTALL);
    private static final Pattern SCRIPT_BODY = Pattern.compile(
            "(<(script|style)\\b[^>]*>).*?</\\2\\s*>", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);

    private TagCounter() {
    }

    public static String fetch(String url) throws IOException {
        try (InputStream in = URI.create(url).toURL().openStream()) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    public static SortedMap<String, Integer> count(String html) {
        SortedMap<String, Integer> counts = new TreeMap<>();
        String markup = SCRIPT_BODY.matcher(COMMENT.matcher(html).replaceAll("")).replaceAll("$1");
        Matcher matcher = OPENING_TAG.matcher(markup);
        while (matcher.find()) {
            counts.merge(matcher.group(1).toLowerCase(Locale.ROOT), 1, Integer::sum);
        }
        return counts;
    }

    public static List<Map.Entry<String, Integer>> byFrequency(Map<String, Integer> counts) {
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort(Map.Entry.<String, Integer>comparingByValue().thenComparing(Map.Entry.comparingByKey()));
        return entries;
    }
}
