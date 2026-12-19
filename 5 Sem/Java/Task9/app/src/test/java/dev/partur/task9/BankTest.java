package dev.partur.task9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {
    private final Bank bank = new Bank();

    @Test
    void transferMovesMoney() {
        Account a = new Account(1, 100);
        Account b = new Account(2, 0);
        assertTrue(bank.transfer(a, b, 30));
        assertEquals(70, a.getBalance());
        assertEquals(30, b.getBalance());
    }

    @Test
    void transferFailsWithoutFunds() {
        Account a = new Account(1, 10);
        Account b = new Account(2, 0);
        assertFalse(bank.transfer(a, b, 11));
        assertEquals(10, a.getBalance());
        assertEquals(0, b.getBalance());
    }

    @Test
    @Timeout(10)
    void opposingTransfersDoNotDeadlock() throws InterruptedException {
        Account a = new Account(1, 1_000);
        Account b = new Account(2, 1_000);
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 1_000; i++) {
            boolean forward = i % 2 == 0;
            threads.add(Thread.ofPlatform().start(() -> {
                for (int k = 0; k < 100; k++) {
                    bank.transfer(forward ? a : b, forward ? b : a, 1);
                }
            }));
        }
        for (Thread thread : threads) {
            thread.join();
        }
        assertEquals(2_000, bank.total(List.of(a, b)));
    }

    @Test
    @Timeout(30)
    void totalIsPreservedUnderLoad() throws InterruptedException {
        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            accounts.add(new Account(i, ThreadLocalRandom.current().nextInt(1_000)));
        }
        long before = bank.total(accounts);
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 2_000; i++) {
            threads.add(Thread.ofPlatform().start(() -> {
                ThreadLocalRandom r = ThreadLocalRandom.current();
                bank.transfer(accounts.get(r.nextInt(100)), accounts.get(r.nextInt(100)), r.nextInt(500));
            }));
        }
        for (Thread thread : threads) {
            thread.join();
        }
        assertEquals(before, bank.total(accounts));
        assertTrue(accounts.stream().allMatch(a -> a.getBalance() >= 0));
    }
}
