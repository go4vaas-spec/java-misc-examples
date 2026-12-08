package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/** forEach, count, min/max, reduce, anyMatch/allMatch/noneMatch, findFirst/findAny, toArray. */
public class TerminalOperationsExamples {
    public static void main(String[] args) {
        List<Employee> emps = Employee.sample();
        List<Integer> nums = Arrays.asList(4, 7, 1, 9, 3);

        System.out.print("forEach           : ");
        nums.forEach(n -> System.out.print(n + " "));
        System.out.println();

        System.out.println("count (> 3)       : " + nums.stream().filter(n -> n > 3).count());
        System.out.println("min / max         : " + nums.stream().min(Integer::compare).get()
                + " / " + nums.stream().max(Integer::compare).get());

        System.out.println("reduce sum        : " + nums.stream().reduce(0, Integer::sum));
        System.out.println("reduce product    : " + nums.stream().reduce(1, (a, b) -> a * b));
        Optional<Integer> noIdentity = nums.stream().reduce(Integer::max);
        System.out.println("reduce max (Opt)  : " + noIdentity.get());
        System.out.println("concat names      : " + emps.stream().map(Employee::getName)
                .reduce("", (a, b) -> a.isEmpty() ? b : a + "|" + b));

        System.out.println("anyMatch age>40   : " + emps.stream().anyMatch(e -> e.getAge() > 40));
        System.out.println("allMatch sal>50k  : " + emps.stream().allMatch(e -> e.getSalary() > 50000));
        System.out.println("noneMatch Finance : " + emps.stream().noneMatch(e -> e.getDept().equals("Finance")));

        System.out.println("findFirst Sales   : " + emps.stream()
                .filter(e -> e.getDept().equals("Sales")).findFirst().get());

        Integer[] arr = nums.stream().sorted().toArray(Integer[]::new);
        System.out.println("toArray (sorted)  : " + Arrays.toString(arr));

        Employee oldest = emps.stream()
                .max((a, b) -> Integer.compare(a.getAge(), b.getAge())).get();
        System.out.println("Oldest employee   : " + oldest + " (" + oldest.getAge() + ")");
    }
}
