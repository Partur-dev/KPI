package dev.partur.task10;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.Locale;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class Task10Test {
    @AfterEach
    void resetLocale() {
        Messages.setLocale(Messages.LOCALES.getFirst());
    }

    @Test
    void reflectionChangesTypedString() throws ReflectiveOperationException {
        String typed = new Scanner("abc\n").nextLine();
        StringReflection.replace(typed, "Привіт, longer value");
        assertEquals("Привіт, longer value", typed);
        assertEquals("Привіт, longer value".hashCode(), typed.hashCode());
        assertEquals(20, typed.length());
    }

    @Test
    void reflectionChangesInternedLiteral() throws ReflectiveOperationException {
        String literal = "task10 test literal";
        StringReflection.replace(literal, "changed");
        assertEquals("changed", "task10 test literal");
    }

    @Test
    void bundlesHaveSameKeys() {
        assertEquals(Messages.load(Locale.of("uk")).keySet(), Messages.load(Locale.ENGLISH).keySet());
    }

    @Test
    void switchingLocaleChangesText() {
        Messages.setLocale(Locale.ENGLISH);
        assertEquals("Unknown command.", Messages.get("error.command"));
        Messages.setLocale(Locale.of("uk"));
        assertEquals("Невідома команда.", Messages.get("error.command"));
        assertEquals("Книги, видані після 2020 року:", Messages.get("books.after", 2020));
    }

    @Test
    void loggingConfigFiltersByLevel() throws Exception {
        try (InputStream config = App.class.getResourceAsStream("/logging.properties")) {
            LogManager.getLogManager().readConfiguration(config);
        }
        Logger logger = Logger.getLogger(BookModel.class.getName());
        assertTrue(logger.isLoggable(Level.FINE));
        assertFalse(logger.isLoggable(Level.FINER));
        LogManager manager = LogManager.getLogManager();
        assertEquals("WARNING", manager.getProperty("java.util.logging.ConsoleHandler.level"));
        assertEquals("FINE", manager.getProperty("java.util.logging.FileHandler.level"));
    }
}
