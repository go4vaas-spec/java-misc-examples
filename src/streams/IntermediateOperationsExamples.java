package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/** filter, map, flatMap, distinct, sorted, peek, limit, skip. Intermediate ops are lazy. */
public class IntermediateOperationsExamples {
    public static void main(String[] args) {
        List<Employee> emps = Employee.sample();
        List<Integer> nums = Arrays.asList(5, 3, 8, 3, 1, 9, 8, 2);

        System.out.println("filter (IT)       : " + emps.stream()
                .filter(e -> e.getDept().equals("IT")).collect(Collectors.toList()));

        System.out.println("map (names)       : " + emps.stream()
                .map(Employee::getName).collect(Collectors.toList()));

        System.out.println("flatMap (skills)  : " + emps.stream()
                .flatMap(e -> e.getSkills().stream()).distinct().sorted()
                .collect(Collectors.toList()));

        System.out.println("distinct          : " + nums.stream().distinct().collect(Collectors.toList()));
        System.out.println("sorted            : " + nums.stream().sorted().collect(Collectors.toList()));
        System.out.println("sorted desc       : " + nums.stream()
                .sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
        System.out.println("skip(2).limit(3)  : " + nums.stream().skip(2).limit(3).collect(Collectors.toList()));

        System.out.println("Top 3 earners     : " + emps.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3).collect(Collectors.toList()));

        // Laziness: nothing runs until a terminal operation, and short-circuiting stops early
        System.out.println("Laziness demo (findFirst even > 4):");
        Integer first = nums.stream()
                .peek(n -> System.out.println("  looking at " + n))
                .filter(n -> n > 4)
                .filter(n -> n % 2 == 0)
                .findFirst()
                .orElse(-1);
        System.out.println("  result = " + first + "  (stopped as soon as it was found)");
    }
}
