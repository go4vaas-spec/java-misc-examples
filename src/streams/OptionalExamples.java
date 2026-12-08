package streams;

import java.util.List;
import java.util.Optional;

/** Optional: the result type of findFirst, min, max, reduce. Avoids null checks. */
public class OptionalExamples {
    public static void main(String[] args) {
        List<Employee> emps = Employee.sample();

        Optional<Employee> finance = emps.stream().filter(e -> e.getDept().equals("Finance")).findFirst();
        Optional<Employee> it = emps.stream().filter(e -> e.getDept().equals("IT")).findFirst();

        System.out.println("isPresent (Finance) : " + finance.isPresent());
        System.out.println("isPresent (IT)      : " + it.isPresent());

        System.out.println("orElse              : " + finance.map(Employee::getName).orElse("nobody"));
        System.out.println("orElseGet           : " + finance.map(Employee::getName).orElseGet(() -> "computed default"));
        System.out.print("ifPresent           : ");
        it.ifPresent(e -> System.out.println("found " + e.getName()));

        System.out.println("map + filter        : " + it
                .filter(e -> e.getSalary() > 60000)
                .map(e -> e.getName() + " earns > 60k")
                .orElse("no match"));

        Optional<String> maybeNull = Optional.ofNullable(null);
        System.out.println("ofNullable(null)    : " + maybeNull.isPresent());

        try {
            finance.orElseThrow(() -> new IllegalArgumentException("No Finance employee"));
        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow         : " + e.getMessage());
        }
    }
}
