package streams;

import java.util.Arrays;
import java.util.List;

/** Sample data used by the stream examples. */
public class Employee {
    private final String name;
    private final String dept;
    private final double salary;
    private final int age;
    private final List<String> skills;

    public Employee(String name, String dept, double salary, int age, String... skills) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.age = age;
        this.skills = Arrays.asList(skills);
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getSalary() { return salary; }
    public int getAge() { return age; }
    public List<String> getSkills() { return skills; }

    @Override
    public String toString() { return name; }

    public static List<Employee> sample() {
        return Arrays.asList(
                new Employee("Ravi", "IT", 70000, 29, "Java", "SQL"),
                new Employee("Anna", "HR", 55000, 41, "Recruiting"),
                new Employee("John", "IT", 90000, 35, "Java", "AWS", "Docker"),
                new Employee("Mia", "HR", 60000, 26, "Payroll", "SQL"),
                new Employee("Zoe", "Sales", 55000, 31, "Negotiation"),
                new Employee("Alex", "Sales", 82000, 45, "Negotiation", "CRM"),
                new Employee("Priya", "IT", 76000, 24, "Python", "AWS"));
    }
}
