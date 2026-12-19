package dev.partur.task10;

import java.lang.reflect.Field;

/**
 * Змінює вміст наявного об'єкта String через рефлексію.
 * Починаючи з Java 9 (Compact Strings) поле {@code value} має тип {@code byte[]}, а не
 * {@code char[]}, і поруч лежить {@code coder} (LATIN1 / UTF16), тож міняємо обидва
 * і скидаємо кешований хеш.
 */
public final class StringReflection {
    private StringReflection() {
    }

    public static void replace(String target, String replacement) throws ReflectiveOperationException {
        Field value = field("value");
        Field coder = field("coder");
        value.set(target, ((byte[]) value.get(replacement)).clone());
        coder.setByte(target, coder.getByte(replacement));
        field("hash").setInt(target, 0);
        field("hashIsZero").setBoolean(target, false);
    }

    private static Field field(String name) throws NoSuchFieldException {
        Field field = String.class.getDeclaredField(name);
        field.setAccessible(true); // needs --add-opens java.base/java.lang=ALL-UNNAMED
        return field;
    }
}
