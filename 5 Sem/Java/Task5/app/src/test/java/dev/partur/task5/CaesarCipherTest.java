package dev.partur.task5;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.*;

class CaesarCipherTest {
    @Test
    void shiftsEachCharByKeyCode() {
        assertEquals("bcd", CaesarCipher.encrypt("abc", (char) 1));
        assertEquals("abc", CaesarCipher.decrypt("bcd", (char) 1));
    }

    @Test
    void decryptRestoresOriginalText() {
        String text = "Привіт, Java! 123 ґїє";

        String encrypted = CaesarCipher.encrypt(text, 'K');

        assertNotEquals(text, encrypted);
        assertEquals(text, CaesarCipher.decrypt(encrypted, 'K'));
    }

    @Test
    void roundTripsEvenWhenCodeOverflows() {
        String text = "￿￾";
        assertEquals(text, CaesarCipher.decrypt(CaesarCipher.encrypt(text, 'z'), 'z'));
    }

    @Test
    void filtersEncryptSingleCharsArraysAndStrings() throws IOException {
        StringWriter out = new StringWriter();
        try (Writer writer = new CaesarCipher.EncryptingWriter(out, (char) 1)) {
            writer.write('a');
            writer.write(new char[] { 'b', 'c' });
            writer.write("de", 0, 2);
        }
        assertEquals("bcdef", out.toString());

        try (Reader reader = new CaesarCipher.DecryptingReader(new StringReader(out.toString()), (char) 1)) {
            assertEquals('a', reader.read());
            char[] rest = new char[4];
            assertEquals(4, reader.read(rest, 0, 4));
            assertArrayEquals("bcde".toCharArray(), rest);
            assertEquals(-1, reader.read());
        }
    }
}
