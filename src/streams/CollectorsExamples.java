package streams;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

/** The Collectors toolbox: toMap, groupingBy with downstream collectors, partitioningBy, joining, stats. */
public class CollectorsExamples {
    public static void main(String[] args) {
        List<Employee> emps = Employee.sample();

        Map<String, Double> salaryByName = emps.stream()
                .collect(Collectors.toMap(Employee::getName, Employee::getSalary, (a, b) -> a, TreeMap::new));
        System.out.println("toMap name->salary  : " + salaryByName);

        Map<String, Employee> byName = emps.stream()
                .collect(Collectors.toMap(Employee::getName, Function.identity()));
        System.out.println("toMap name->emp     : get(John) = " + byName.get("John"));

        TreeSet<String> depts = emps.stream()
                .map(Employee::getDept).collect(Collectors.toCollection(TreeSet::new));
        System.out.println("toCollection TreeSet: " + depts);

        Map<String, List<Employee>> byDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new, Collectors.toList()));
        System.out.println("groupingBy dept     : " + byDept);

        Map<String, Long> countByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new, Collectors.counting()));
        System.out.println("count per dept      : " + countByDept);

        Map<String, Double> avgSalary = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("avg salary per dept : " + avgSalary);

        Map<String, Double> totalSalary = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new,
                        Collectors.summingDouble(Employee::getSalary)));
        System.out.println("total per dept      : " + totalSalary);

        Map<String, Optional<Employee>> topPaid = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new,
                        Collectors.maxBy((a, b) -> Double.compare(a.getSalary(), b.getSalary()))));
        System.out.print("top paid per dept   : ");
        topPaid.forEach((d, e) -> System.out.print(d + "=" + e.get() + " "));
        System.out.println();

        Map<String, String> namesByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, TreeMap::new,
                        Collectors.mapping(Employee::getName, Collectors.joining(", "))));
        System.out.println("names per dept      : " + namesByDept);

        Map<Boolean, List<Employee>> over30 = emps.stream()
                .collect(Collectors.partitioningBy(e -> e.getAge() > 30));
        System.out.println("partition age > 30  : " + over30);

        DoubleSummaryStatistics stats = emps.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));
        System.out.printf("salary stats        : count=%d min=%.0f max=%.0f avg=%.2f sum=%.0f%n",
                stats.getCount(), stats.getMin(), stats.getMax(), stats.getAverage(), stats.getSum());

        int nameCount = emps.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), List::size));
        System.out.println("collectingAndThen   : list size = " + nameCount);
    }
}
