package dev.partur.task7;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

public final class SuperPrimeCounter {
    public static final IntPredicate IS_PRIME = n -> n > 1
            && IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0);

    public static final IntUnaryOperator REVERSE = n -> Integer
            .parseInt(new StringBuilder(String.valueOf(n)).reverse().toString());

    public static final IntPredicate IS_SUPER_PRIME = n -> IS_PRIME.test(n) && IS_PRIME.test(REVERSE.applyAsInt(n));

    private SuperPrimeCounter() {
    }

    public static int countSuperPrimes(int n) {
        if (n < 1 || n > 1000) {
            throw new IllegalArgumentException("N should be in [1; 1000], got: " + n);
        }
        // [1; n]
        return (int) IntStream.rangeClosed(1, n).filter(IS_SUPER_PRIME).count();
    }
}
