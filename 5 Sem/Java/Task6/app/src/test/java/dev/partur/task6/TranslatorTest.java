package dev.partur.task6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TranslatorTest {
    private Translator translator;

    @BeforeEach
    void setUp() {
        translator = new Translator();
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("i", "я");
        translator.addWord("love", "люблю");
        translator.addWord("cats", "котів");
    }

    @Test
    void translatesPhraseWordByWord() {
        assertEquals("я люблю котів", translator.translate("i love cats"));
    }

    @Test
    void keepsPunctuationSpacingAndCapitalisation() {
        assertEquals("Привіт,  світ!", translator.translate("Hello,  world!"));
        assertEquals("Я люблю котів.", translator.translate("I love cats."));
    }

    @Test
    void leavesUnknownWordsUntouched() {
        assertEquals("я люблю dogs", translator.translate("i love dogs"));
    }

    @Test
    void lookupIsCaseInsensitive() {
        translator.addWord("Java", "джава");
        assertEquals("джава", translator.getDictionary().get("java"));
        assertEquals("Джава", translator.translate("JAVA"));
    }

    @Test
    void addingSameWordReplacesTranslation() {
        translator.addWord("world", "мир");
        assertEquals("мир", translator.translate("world"));
        assertEquals(5, translator.getDictionary().size());
    }

    @Test
    void translationWithRegexSpecialCharsIsInsertedLiterally() {
        translator.addWord("price", "ціна $1 \\");
        assertEquals("ціна $1 \\", translator.translate("price"));
    }

    @Test
    void rejectsInvalidWords() {
        assertThrows(IllegalArgumentException.class, () -> translator.addWord("", "щось"));
        assertThrows(IllegalArgumentException.class, () -> translator.addWord("cat", "  "));
        assertThrows(IllegalArgumentException.class, () -> translator.addWord("two words", "два слова"));
        assertThrows(IllegalArgumentException.class, () -> translator.addWord("кіт", "кіт"));
    }

    @Test
    void emptyPhraseTranslatesToEmpty() {
        assertEquals("", translator.translate(""));
    }
}
