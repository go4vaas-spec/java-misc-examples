package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** Common interview-style stream problems. */
public class StreamPracticeProblems {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 15, 8, 49, 25, 98, 32, 15, 8);

        // 1. Second highest distinct number
        Integer secondHighest = nums.stream().distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println("1. Second highest           : " + secondHighest);

        // 2. Duplicates
        List<Integer> duplicates = nums.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey).sorted().collect(Collectors.toList());
        System.out.println("2. Duplicates               : " + duplicates);

        // 3. Numbers starting with 1
        System.out.println("3. Starting with '1'        : " + nums.stream()
                .map(String::valueOf).filter(s -> s.startsWith("1")).collect(Collectors.toList()));

        // 4. First non-repeated character
        String text = "swiss";
        Character firstUnique = text.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println("4. First unique in '" + text + "'   : " + firstUnique);

        // 5. Character frequency
        System.out.println("5. Char frequency 'banana'  : " + "banana".chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())));

        // 6. Reverse each word
        String sentence = "java streams are fun";
        System.out.println("6. Reverse each word        : " + Arrays.stream(sentence.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString()).collect(Collectors.joining(" ")));

        // 7. Longest word
        System.out.println("7. Longest word             : " + Arrays.stream(sentence.split(" "))
                .max(Comparator.comparingInt(String::length)).get());

        // 8. Fibonacci first 10
        System.out.println("8. Fibonacci (10)           : " + java.util.stream.Stream
                .iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(10).map(f -> f[0]).collect(Collectors.toList()));

        // 9. Palindrome check
        String word = "racecar";
        boolean palindrome = IntStream.range(0, word.length() / 2)
                .allMatch(i -> word.charAt(i) == word.charAt(word.length() - 1 - i));
        System.out.println("9. '" + word + "' palindrome?    : " + palindrome);

        // 10. Highest paid employee per department (name only)
        Map<String, String> topByDept = Employee.sample().stream()
                .collect(Collectors.groupingBy(Employee::getDept, java.util.TreeMap::new,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                o -> o.get().getName())));
        System.out.println("10. Top paid per dept       : " + topByDept);
    }
}
