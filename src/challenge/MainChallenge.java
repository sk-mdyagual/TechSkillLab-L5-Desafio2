package challenge;

import java.time.Month;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MainChallenge {
    public static void main(String[] args) {
        inactiveEmployeesWithTerminationOnMonth(Month.JULY);
        //inactiveEmployeesWithTerminationOnMonth(Month.DECEMBER);
        employeesByGender();
        averageSalaryPerDepartment();
        sortBySalary();
        mostSeniorEmployee();
    }

    static void inactiveEmployeesWithTerminationOnMonth(Month month) {
        System.out.println("\n==========FILTER INACTIVE AND TERMINATED ON MONTH " + month.toString() + "==========");
        var baseEmployees = Utils.generateEmployees();
        Predicate<Employee> isInactiveAndTerminatedOnMonth = (Employee e) -> !e.isActive() && e.terminationDate().getMonth().compareTo(month) == 0;

        var result = baseEmployees.stream()
                .filter(isInactiveAndTerminatedOnMonth)
                .toList();
        result.forEach(System.out::println);
    }

    static void employeesByGender() {
        System.out.println("\n==========EMPLOYEES BY GENDER==========");
        var baseEmployees = Utils.generateEmployees();

        System.out.println("\n----------EMPLOYEE COUNT BY GENDER----------");
        var employeeCount = baseEmployees.stream().collect(Collectors.groupingBy(Employee::gender, Collectors.counting()));
        System.out.println(employeeCount);

        System.out.println("\n----------EMPLOYEES LISTED BY GENDER----------");
        var employeesListedByGender = baseEmployees.stream().collect(Collectors.groupingBy(Employee::gender));
        employeesListedByGender.forEach((gender, employees) -> {
            System.out.println(gender.name() + " employees: " + employees);
            System.out.println(gender.name() + " employees (summarized): " + employees.stream().map(e -> e.name() + " " + e.lastName()).toList() + "\n");
        });
    }

    static void averageSalaryPerDepartment() {
        System.out.println("\n==========AVERAGE SALARY PER DEPARTMENT==========");
        var baseEmployees = Utils.generateEmployees();

        var result = baseEmployees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::department,
                                Collectors.averagingDouble(e -> e.salary().doubleValue())
                        )
                );

        System.out.println(result);
    }

    static void sortBySalary() {
        System.out.println("\n==========EMPLOYEES SORTED BY SALARY DESC==========");
        var baseEmployees = Utils.generateEmployees();

        var result = baseEmployees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .toList();
        result.forEach(System.out::println);
    }

    static void mostSeniorEmployee() {
        System.out.println("\n==========MOST SENIOR EMPLOYEE==========");
        var baseEmployees = Utils.generateEmployees();

        var result = baseEmployees.stream().min(Comparator.comparing(Employee::startDate));
        result.ifPresent(System.out::println);
    }
}
