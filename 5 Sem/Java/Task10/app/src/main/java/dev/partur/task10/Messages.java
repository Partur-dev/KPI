package dev.partur.task10;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/** Тексти інтерфейсу з resources/location/messages_*.properties. */
public final class Messages {
    public static final List<Locale> LOCALES = List.of(Locale.of("uk"), Locale.ENGLISH);

    private static ResourceBundle bundle = load(LOCALES.getFirst());

    private Messages() {
    }

    static ResourceBundle load(Locale locale) {
        // No fallback to the system locale: an unknown locale must not silently switch the language.
        return ResourceBundle.getBundle("location.messages", locale,
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES));
    }

    public static void setLocale(Locale locale) {
        bundle = load(locale);
    }

    public static Locale getLocale() {
        return bundle.getLocale();
    }

    public static String get(String key, Object... args) {
        return String.format(bundle.getLocale(), bundle.getString(key), args);
    }
}
