package dev.partur.task6;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Translator {
    private static final Pattern WORD = Pattern.compile("[A-Za-z]+(?:'[A-Za-z]+)?");

    private final HashMap<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        if (english == null || english.isBlank() || ukrainian == null || ukrainian.isBlank()) {
            throw new IllegalArgumentException("Обидва слова мають бути непорожніми.");
        }
        if (!WORD.matcher(english.strip()).matches()) {
            throw new IllegalArgumentException("Англійське слово має складатися з латинських літер: " + english);
        }
        dictionary.put(english.strip().toLowerCase(Locale.ROOT), ukrainian.strip());
    }

    public String translate(String phrase) {
        return WORD.matcher(phrase).replaceAll(match -> {
            String word = match.group();
            String translation = dictionary.get(word.toLowerCase(Locale.ROOT));
            if (translation == null) {
                return Matcher.quoteReplacement(word);
            }
            if (Character.isUpperCase(word.charAt(0))) {
                translation = translation.substring(0, 1).toUpperCase(Locale.ROOT) + translation.substring(1);
            }
            return Matcher.quoteReplacement(translation);
        });
    }

    public Map<String, String> getDictionary() {
        return Map.copyOf(dictionary);
    }
}
