package dev.partur.task9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RingBufferTest {
    @Test
    void keepsFifoOrderAcrossWrapAround() throws InterruptedException {
        RingBuffer<Integer> buffer = new RingBuffer<>(3);
        for (int round = 0; round < 5; round++) {
            for (int i = 0; i < 3; i++) {
                buffer.put(round * 10 + i);
            }
            for (int i = 0; i < 3; i++) {
                assertEquals(round * 10 + i, buffer.take());
            }
        }
    }

    @Test
    @Timeout(5)
    void putBlocksWhenFullTakeBlocksWhenEmpty() throws InterruptedException {
        RingBuffer<Integer> buffer = new RingBuffer<>(1);
        buffer.put(1);
        Thread producer = Thread.ofPlatform().start(() -> {
            try {
                buffer.put(2);
            } catch (InterruptedException ignored) {
            }
        });
        producer.join(200);
        assertTrue(producer.isAlive(), "put must wait while the buffer is full");
        assertEquals(1, buffer.take());
        producer.join();
        assertEquals(2, buffer.take());

        Thread consumer = Thread.ofPlatform().start(() -> {
            try {
                buffer.take();
            } catch (InterruptedException ignored) {
            }
        });
        consumer.join(200);
        assertTrue(consumer.isAlive(), "take must wait while the buffer is empty");
        buffer.put(3);
        consumer.join();
    }

    @Test
    @Timeout(10)
    void manyProducersLoseNothing() throws InterruptedException {
        RingBuffer<Integer> buffer = new RingBuffer<>(4);
        Thread[] producers = new Thread[5];
        for (int p = 0; p < producers.length; p++) {
            int base = p * 1_000;
            producers[p] = Thread.ofPlatform().start(() -> {
                try {
                    for (int i = 0; i < 1_000; i++) {
                        buffer.put(base + i);
                    }
                } catch (InterruptedException ignored) {
                }
            });
        }
        Set<Integer> seen = new HashSet<>();
        for (int i = 0; i < 5_000; i++) {
            seen.add(buffer.take());
        }
        assertEquals(5_000, seen.size());
    }
}
