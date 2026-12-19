package dev.partur.task9;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class App {
    static final int ACCOUNTS = 200;
    static final int THREADS = 5000;
    static final int PRODUCERS = 5;
    static final int TRANSLATORS = 2;
    static final int MESSAGES = 100;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Task 1. Переказ коштів ===");
        bankDemo();
        System.out.println("\n=== Task 2. Producer-consumer ===");
        producerConsumerDemo();
    }

    static void bankDemo() throws InterruptedException {
        Bank bank = new Bank();
        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < ACCOUNTS; i++) {
            accounts.add(new Account(i, ThreadLocalRandom.current().nextInt(0, 10_000)));
        }
        long before = bank.total(accounts);

        List<Thread> threads = new ArrayList<>();
        AtomicInteger done = new AtomicInteger();
        for (int i = 0; i < THREADS; i++) {
            threads.add(Thread.ofPlatform().start(() -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                Account from = accounts.get(random.nextInt(ACCOUNTS));
                Account to = accounts.get(random.nextInt(ACCOUNTS));
                if (bank.transfer(from, to, random.nextInt(0, 5_000))) {
                    done.incrementAndGet();
                }
            }));
        }
        for (Thread thread : threads) {
            thread.join();
        }

        long after = bank.total(accounts);
        boolean negative = accounts.stream().anyMatch(a -> a.getBalance() < 0);
        System.out.printf("Рахунків: %d, потоків: %d, успішних переказів: %d%n", ACCOUNTS, THREADS, done.get());
        System.out.printf("Сума до: %d, після: %d — %s%n", before, after, before == after ? "збігається" : "НЕ збігається");
        System.out.println("Від'ємні рахунки: " + (negative ? "є" : "немає"));
    }

    static void producerConsumerDemo() throws InterruptedException {
        RingBuffer<String> generated = new RingBuffer<>(10);
        RingBuffer<String> translated = new RingBuffer<>(10);

        for (int n = 1; n <= PRODUCERS; n++) {
            int number = n;
            daemon(() -> {
                for (int i = 1; ; i++) {
                    generated.put("Потік № " + number + " згенерував повідомлення " + i);
                }
            });
        }
        for (int n = PRODUCERS + 1; n <= PRODUCERS + TRANSLATORS; n++) {
            int number = n;
            daemon(() -> {
                while (true) {
                    translated.put("Потік № " + number + " переклав повідомлення «" + generated.take() + "»");
                }
            });
        }

        for (int i = 1; i <= MESSAGES; i++) {
            System.out.printf("%3d. %s%n", i, translated.take());
        }
    }

    interface Job {
        void run() throws InterruptedException;
    }

    // Daemon threads die with main, otherwise the endless producers keep the JVM alive.
    private static void daemon(Job job) {
        Thread thread = new Thread(() -> {
            try {
                job.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}
