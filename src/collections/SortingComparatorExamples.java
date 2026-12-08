package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Comparable vs Comparator, chained comparators. */
public class SortingComparatorExamples {

    static class Employee implements Comparable<Employee> {
        private final String name;
        private final String dept;
        private final double salary;

        Employee(String name, String dept, double salary) {
            this.name = name;
            this.dept = dept;
            this.salary = salary;
        }

        String getName() { return name; }
        String getDept() { return dept; }
        double getSalary() { return salary; }

        @Override
        public int compareTo(Employee other) {   // natural order: by name
            return name.compareTo(other.name);
        }

        @Override
        public String toString() {
            return name + "(" + dept + ", " + salary + ")";
        }
    }

    public static void main(String[] args) {
        List<Employee> emps = new ArrayList<>(Arrays.asList(
                new Employee("Ravi", "IT", 70000),
                new Employee("Anna", "HR", 55000),
                new Employee("John", "IT", 90000),
                new Employee("Mia", "HR", 60000),
                new Employee("Zoe", "Sales", 55000)));

        Collections.sort(emps);
        System.out.println("Natural (name)     : " + emps);

        emps.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("Salary desc        : " + emps);

        emps.sort(Comparator.comparing(Employee::getDept)
                .thenComparing(Employee::getSalary, Comparator.reverseOrder()));
        System.out.println("Dept, salary desc  : " + emps);

        List<String> words = new ArrayList<>(Arrays.asList("pear", "fig", "banana", "kiwi"));
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("Words by length    : " + words);
    }
}
