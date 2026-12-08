package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** Different ways to create a stream. */
public class StreamCreationExamples {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b", "c");
        System.out.println("From collection   : " + list.stream().collect(Collectors.toList()));

        String[] array = {"x", "y", "z"};
        System.out.println("From array        : " + Arrays.stream(array).collect(Collectors.joining(",")));

        System.out.println("Stream.of         : " + Stream.of(1, 2, 3).collect(Collectors.toList()));

        System.out.println("IntStream.range   : " + IntStream.range(1, 5).boxed().collect(Collectors.toList()));
        System.out.println("rangeClosed       : " + IntStream.rangeClosed(1, 5).boxed().collect(Collectors.toList()));

        // Infinite streams must be limited
        System.out.println("iterate (x2)      : "
                + Stream.iterate(1, n -> n * 2).limit(8).collect(Collectors.toList()));
        System.out.println("generate          : "
                + Stream.generate(() -> "hi").limit(3).collect(Collectors.toList()));

        System.out.println("String chars      : "
                + "hello".chars().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.toList()));

        System.out.println("Empty stream count: " + Stream.empty().count());

        // A stream can only be consumed once
        Stream<String> s = list.stream();
        s.forEach(x -> { });
        try {
            s.forEach(x -> { });
        } catch (IllegalStateException e) {
            System.out.println("Reuse a stream    : IllegalStateException - " + e.getMessage());
        }
    }
}
