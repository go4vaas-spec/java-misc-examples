package streams;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** IntStream / DoubleStream: avoid boxing, get sum/average/stats directly. */
public class PrimitiveStreamsExamples {
    public static void main(String[] args) {
        List<Employee> emps = Employee.sample();

        double payroll = emps.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println("Total payroll       : " + payroll);

        double avgAge = emps.stream().mapToInt(Employee::getAge).average().orElse(0);
        System.out.printf("Average age         : %.2f%n", avgAge);

        IntSummaryStatistics ageStats = emps.stream().mapToInt(Employee::getAge).summaryStatistics();
        System.out.println("Age stats           : " + ageStats);

        System.out.println("Sum 1..100          : " + IntStream.rangeClosed(1, 100).sum());

        System.out.println("Squares 1..5        : " + IntStream.rangeClosed(1, 5)
                .map(n -> n * n).boxed().collect(Collectors.toList()));

        long factorial10 = IntStream.rangeClosed(1, 10).asLongStream().reduce(1, (a, b) -> a * b);
        System.out.println("10!                 : " + factorial10);

        System.out.println("Primes < 50         : " + IntStream.range(2, 50)
                .filter(PrimitiveStreamsExamples::isPrime).boxed().collect(Collectors.toList()));

        int[] arr = {3, 8, 1, 6};
        System.out.println("Max of int[]        : " + Arrays.stream(arr).max().getAsInt());

        // Index-based loop as a stream
        List<String> names = Arrays.asList("a", "b", "c");
        IntStream.range(0, names.size())
                .forEach(i -> System.out.println("  index " + i + " -> " + names.get(i)));
    }

    private static boolean isPrime(int n) {
        return IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0);
    }
}
