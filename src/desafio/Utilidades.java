package desafio;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Utilidades {
    static List<Empleado> generateEmployees() {
        List<challenge.Empleado> employees = new ArrayList<>();
        employees.add(new Empleado("Gabriel", "Ronaldo", Empleado.Gender.MALE, Empleado.Department.IT, "Software Engineer", new BigDecimal(10000), LocalDate.parse("2024-09-01"), Boolean.TRUE));
        employees.add(new Empleado("Sofia", "Messi", Empleado.Gender.FEMALE, Empleado.Department.SECURITY, "Security Analyst", new BigDecimal(8500), LocalDate.parse("2024-07-21"), Boolean.TRUE));
        employees.add(new Empleado("Pablo", "Bale", Empleado.Gender.MALE, Empleado.Department.DATA, "Data Engineer", new BigDecimal(15540), LocalDate.parse("2023-01-02"), Boolean.TRUE));
        employees.add(new Empleado("Luisa", "Benzema", Empleado.Gender.FEMALE, Empleado.Department.DATA, "Data Analyst", new BigDecimal(8200), LocalDate.parse("2020-09-06"), Boolean.FALSE));
        employees.add(new Empleado("Maria José", "Yamal", Empleado.Gender.FEMALE, Empleado.Department.HUMAN_RESOURCES, "Psychologist", new BigDecimal(5500), LocalDate.parse("2025-06-10"), Boolean.TRUE));
        employees.add(new Empleado("Esteban", "Moreno", Empleado.Gender.MALE, Empleado.Department.IT, "Software Engineer", new BigDecimal(9800), LocalDate.parse("2023-09-01"), Boolean.FALSE));
        employees.add(new Empleado("Dayro", "Moreno", Empleado.Gender.MALE, Empleado.Department.IT, "AI Prompt Engineer", new BigDecimal(30000), LocalDate.parse("2024-08-01"), LocalDate.parse("2024-12-31")));
        employees.add(new Empleado("Pepita", "Falcao", Empleado.Gender.FEMALE, Empleado.Department.ACCOUNTING, "Accountant", new BigDecimal(7300), LocalDate.parse("2022-09-01"), Boolean.TRUE));
        employees.add(new Empleado("Gabriela", "Rooney", Empleado.Gender.FEMALE, Empleado.Department.ACCOUNTING, "Accountant", new BigDecimal(6750), LocalDate.parse("2021-09-01"), Boolean.FALSE));
        employees.add(new Empleado("Rene", "Higuita", Empleado.Gender.MALE, Empleado.Department.DATA, "AI Data BI Prompter", new BigDecimal(17500), LocalDate.parse("2025-06-01"), LocalDate.parse("2025-07-01")));
        employees.add(new Empleado("Laura", "Chicharito", Empleado.Gender.FEMALE, Empleado.Department.ADMINISTRATIVE, "CEO", new BigDecimal(23000), LocalDate.parse("2020-09-01"), Boolean.FALSE));
        employees.add(new Empleado("John", "Mbappe", Empleado.Gender.MALE, Empleado.Department.HUMAN_RESOURCES, "Psychologist", new BigDecimal(3400), LocalDate.parse("2024-08-01"), Boolean.FALSE));
        employees.add(new Empleado("Leonel", "Alvarez", Empleado.Gender.MALE, Empleado.Department.HUMAN_RESOURCES, "AI Psychology Prompts expert", new BigDecimal(1500), LocalDate.parse("2025-08-01"), LocalDate.parse("2025-08-02")));
        employees.add(new Empleado("Tino", "Asprilla", Empleado.Gender.MALE, Empleado.Department.ACCOUNTING, "AI Accounting Prompt Supervisor", new BigDecimal(7600), LocalDate.parse("2025-04-01"), LocalDate.parse("2025-07-02")));
        return employees;
    }
}