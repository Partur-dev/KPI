package dev.partur.task5;

import java.io.*;

public final class CaesarCipher {
    private CaesarCipher() {
    }

    public static String encrypt(String text, char key) {
        StringWriter result = new StringWriter();
        try (Writer writer = new EncryptingWriter(result, key)) {
            writer.write(text);
        } catch (IOException e) {
            throw new UncheckedIOException(e); // should never happen with StringWriter
        }

        return result.toString();
    }

    public static String decrypt(String text, char key) {
        StringWriter result = new StringWriter();
        try (Reader reader = new DecryptingReader(new StringReader(text), key)) {
            reader.transferTo(result);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        return result.toString();
    }

    public static class EncryptingWriter extends FilterWriter {
        private final char key;

        public EncryptingWriter(Writer out, char key) {
            super(out);
            this.key = key;
        }

        @Override
        public void write(int c) throws IOException {
            super.write((char) (c + key));
        }

        @Override
        public void write(char[] buffer, int offset, int length) throws IOException {
            for (int i = offset; i < offset + length; i++) {
                write(buffer[i]);
            }
        }

        @Override
        public void write(String text, int offset, int length) throws IOException {
            for (int i = offset; i < offset + length; i++) {
                write(text.charAt(i));
            }
        }
    }

    public static class DecryptingReader extends FilterReader {
        private final char key;

        public DecryptingReader(Reader in, char key) {
            super(in);
            this.key = key;
        }

        @Override
        public int read() throws IOException {
            int c = super.read();
            return c == -1 ? -1 : (char) (c - key);
        }

        @Override
        public int read(char[] buffer, int offset, int length) throws IOException {
            int count = super.read(buffer, offset, length);
            for (int i = offset; i < offset + count; i++) {
                buffer[i] = (char) (buffer[i] - key);
            }

            return count;
        }
    }
}
