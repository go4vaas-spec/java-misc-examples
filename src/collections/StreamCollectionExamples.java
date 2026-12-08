package collections;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Java 8 streams over collections: filter, map, group, partition, join. */
public class StreamCollectionExamples {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ravi", "Anna", "John", "Mia", "Zoe", "Alex", "Ravi");

        List<String> upperA = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Starts with A     : " + upperA);

        Set<String> unique = names.stream().collect(Collectors.toSet());
        System.out.println("Unique (toSet)    : " + unique);

        Map<Integer, List<String>> byLength = names.stream()
                .distinct()
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()));
        System.out.println("Group by length   : " + byLength);

        Map<Boolean, List<Integer>> evenOdd = Arrays.asList(1, 2, 3, 4, 5, 6, 7).stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Partition even    : " + evenOdd);

        Map<String, Long> counts = names.stream()
                .collect(Collectors.groupingBy(n -> n, TreeMap::new, Collectors.counting()));
        System.out.println("Counts            : " + counts);

        String joined = names.stream().distinct().sorted().collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Sorted & joined   : " + joined);

        int total = Arrays.asList(10, 20, 30).stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum               : " + total);
    }
}
