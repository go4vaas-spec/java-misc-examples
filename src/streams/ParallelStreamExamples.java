package streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/** Parallel streams: when they help, ordering, and the shared-mutable-state pitfall. */
public class ParallelStreamExamples {
    public static void main(String[] args) {
        long n = 20_000_000L;

        long t0 = System.currentTimeMillis();
        long seqSum = LongStream.rangeClosed(1, n).sum();
        long t1 = System.currentTimeMillis();
        long parSum = LongStream.rangeClosed(1, n).parallel().sum();
        long t2 = System.currentTimeMillis();
        System.out.println("Sequential sum : " + seqSum + " in " + (t1 - t0) + " ms");
        System.out.println("Parallel sum   : " + parSum + " in " + (t2 - t1) + " ms");
        System.out.println("CPU cores      : " + Runtime.getRuntime().availableProcessors());

        System.out.print("forEach (parallel, unordered) : ");
        IntStream.rangeClosed(1, 10).parallel().forEach(i -> System.out.print(i + " "));
        System.out.println();
        System.out.print("forEachOrdered (parallel)     : ");
        IntStream.rangeClosed(1, 10).parallel().forEachOrdered(i -> System.out.print(i + " "));
        System.out.println();

        // Pitfall: adding to a non-thread-safe list from a parallel stream
        List<Integer> unsafe = new ArrayList<>();
        try {
            IntStream.range(0, 10_000).parallel().forEach(unsafe::add);
            System.out.println("Unsafe ArrayList size : " + unsafe.size() + " (expected 10000 - often wrong)");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unsafe ArrayList      : crashed with " + e.getClass().getSimpleName());
        }

        List<Integer> synced = Collections.synchronizedList(new ArrayList<Integer>());
        IntStream.range(0, 10_000).parallel().forEach(synced::add);
        System.out.println("Synchronized list size: " + synced.size());

        List<Integer> collected = IntStream.range(0, 10_000).parallel().boxed().collect(Collectors.toList());
        System.out.println("collect() size        : " + collected.size() + " (best: let the collector do it)");
    }
}
