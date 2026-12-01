package dev.partur.task8;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.SplittableRandom;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class ParallelMonteCarloPi {
    static final long ITERATIONS = 1_000_000_000L;
    static final long SEED = 42;

    private ParallelMonteCarloPi() {
    }

    public static void main(String[] args) throws InterruptedException {
        int threads;
        try {
            threads = Integer.parseInt(args[0]);
            if (threads < 1) {
                throw new NumberFormatException();
            }
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            System.out.println("Usage: ./gradlew run --args='<threads >= 1>'");
            return;
        }

        long start = System.nanoTime();
        double pi = estimatePi(threads, ITERATIONS, SEED);
        double millis = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf(Locale.US, "PI is %s%nTHREADS %d%nITERATIONS %,d%nTIME %.2fms%n",
                pi, threads, ITERATIONS, millis);
    }

    public static double estimatePi(int threads, long iterations, long seed) throws InterruptedException {
        if (threads < 1 || iterations < 1) {
            throw new IllegalArgumentException("threads and iterations must be >= 1");
        }

        SplittableRandom root = new SplittableRandom(seed);
        List<Callable<Long>> tasks = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            long points = iterations / threads + (i < iterations % threads ? 1 : 0);
            SplittableRandom random = root.split();
            tasks.add(() -> countInside(points, random));
        }

        long inside = 0;
        try (ExecutorService pool = Executors.newFixedThreadPool(threads)) {
            for (Future<Long> result : pool.invokeAll(tasks)) {
                inside += result.get();
            }
        } catch (ExecutionException e) {
            throw new IllegalStateException(e.getCause());
        }
        return 4.0 * inside / iterations;
    }

    static long countInside(long points, SplittableRandom random) {
        long inside = 0;
        for (long i = 0; i < points; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();
            if (x * x + y * y <= 1) {
                inside++;
            }
        }
        return inside;
    }
}
