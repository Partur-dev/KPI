package dev.partur.task8;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.SplittableRandom;

import static org.junit.jupiter.api.Assertions.*;

class ParallelMonteCarloPiTest {
    @ParameterizedTest(name = "{0} threads")
    @ValueSource(ints = { 1, 2, 4, 8 })
    void estimateIsCloseToPi(int threads) throws InterruptedException {
        assertEquals(Math.PI, ParallelMonteCarloPi.estimatePi(threads, 10_000_000, 42), 0.01);
    }

    @Test
    void sameSeedAndThreadsGiveSameResult() throws InterruptedException {
        assertEquals(ParallelMonteCarloPi.estimatePi(4, 1_000_000, 7),
                ParallelMonteCarloPi.estimatePi(4, 1_000_000, 7));
    }

    @Test
    void moreThreadsThanPointsStillWorks() throws InterruptedException {
        double pi = ParallelMonteCarloPi.estimatePi(8, 3, 1);
        // 0..3, result - 4 * k / 3.
        assertTrue(pi >= 0 && pi <= 4);
        assertEquals(0, Math.abs(pi * 3 / 4 - Math.round(pi * 3 / 4)), 1e-9);
    }

    @Test
    void countInsideNeverExceedsPoints() {
        long inside = ParallelMonteCarloPi.countInside(1000, new SplittableRandom(1));
        assertTrue(inside > 0 && inside <= 1000);
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> ParallelMonteCarloPi.estimatePi(0, 10, 1));
        assertThrows(IllegalArgumentException.class, () -> ParallelMonteCarloPi.estimatePi(2, 0, 1));
    }
}
