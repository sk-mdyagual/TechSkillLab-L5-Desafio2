package challenge;

import java.time.Month;
import java.util.function.Predicate;

public class MainChallenge {
    public static void main(String[] args) {
        inactiveEmployeesWithTerminationOnMonth(Month.JULY);
//        inactiveEmployeesWithTerminationOnMonth(Month.DECEMBER);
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
}
