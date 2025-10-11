package streams;

import resources.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamChallenge {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        loadEmpleados(empleados);

        //Punto 1: Empleados inactivos con fecha de salida en el mes de julio
        Predicate<Empleado> inactiveAndLeftInJuly = employee -> !employee.getActive()
                && employee.getFechaSal() != null && employee.getFechaSal().getMonthValue() == 7;

        System.out.println("Excercise 1 result");
        List<Empleado> inactiveAndLeftInJulyemployees = new ArrayList<>();
        empleados.stream().filter(inactiveAndLeftInJuly).forEach(inactiveAndLeftInJulyemployees::add);
        System.out.println(inactiveAndLeftInJulyemployees);



        //Punto 2: Mapa de generos y empleados
        Function<List<Empleado>, Map<String, List<Empleado>>> genderMap = list ->
                list.stream()
                        .collect(Collectors.groupingBy(
                                Empleado::getGenero,
                                Collectors.toList()
                        ));
        System.out.println("Excercise 2 result");
        Map<String, List<Empleado>> employeesGender = genderMap.apply(empleados);
        System.out.println(employeesGender);

        //Punto 3: Promedio de salario por departamento
        Function<List<Empleado>, Map<String,Double>> avgSalaryByDept = employees ->
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Empleado::getDepartamento,
                                Collectors.averagingDouble(e -> e.getSalario().doubleValue())
                        ));
        System.out.println("Excercise 3 result");
        Map<String, Double> avgSalary = avgSalaryByDept.apply(empleados);
        System.out.println(avgSalary);

        //Punto 4: Ordenar los empleados por salario de forma descendente
        Comparator<Empleado> bySalaryDesc = (e1, e2) -> e2.getSalario().compareTo(e1.getSalario());
        System.out.println("Excercise 4 result");
        List<Empleado> sortedBySalaryDesc = empleados.stream()
                .sorted(bySalaryDesc)
                .toList();
        System.out.println(sortedBySalaryDesc);

        //Punto 5: Empleado mas antiguo
        Consumer<List<Empleado>> oldestEmployee = empList -> {
            Empleado oldest = empList.stream()
                    .min(Comparator.comparing(Empleado::getFechaIng))
                    .orElse(null);
            System.out.println("Empleado más antiguo: " + oldest);
        };
        System.out.println("Excercise 5 result");
        oldestEmployee.accept(empleados);
    }

    public static void loadEmpleados(List<Empleado> empleadoList){
        empleadoList.add(new Empleado("María", "Rodríguez", "F", "Contabilidad", "Asistente Contable", new BigDecimal(700), LocalDate.parse("2021-04-01")));
        empleadoList.add(new Empleado("Juan", "Gutierrez", "M", "Talento Humano", "Reclutador", new BigDecimal(500), LocalDate.parse("2023-03-11"), LocalDate.parse("2024-04-01"), false));
        empleadoList.add(new Empleado("José", "Albornoz", "M","Contabilidad", "Asistente Contable", new BigDecimal(800), LocalDate.parse("2020-08-15"), LocalDate.parse("2023-05-01"), false));
        empleadoList.add(new Empleado("Julián", "Flores", "M", "Informática", "Soporte TI", new BigDecimal(800), LocalDate.parse("2023-11-01")));
        empleadoList.add(new Empleado("Camila", "Mendoza","F", "Informática", "Desarrollador UI/UX", new BigDecimal(1000), LocalDate.parse("2021-07-08")));
        empleadoList.add(new Empleado("Camilo", "López", "M", "Contabilidad", "Supervisor Contable", new BigDecimal(1500), LocalDate.parse("2020-04-11")));
        empleadoList.add(new Empleado("Manuel", "Játiva", "M", "Contabilidad", "Asistente Contable", new BigDecimal(850), LocalDate.parse("2023-06-03")));
        empleadoList.add(new Empleado("Carlos", "Franco", "M", "Talento Humano", "Reclutador", new BigDecimal(650), LocalDate.parse("2023-01-07"), LocalDate.parse("2024-12-09"), false));
        empleadoList.add(new Empleado("Raúl", "Echeverría", "M", "Informática", "Infraestructura TI", new BigDecimal(950), LocalDate.parse("2020-02-14")));
        empleadoList.add(new Empleado("Estefanía", "Mendoza", "F", "Talento Humano", "Supervisora TH", new BigDecimal(1600), LocalDate.parse("2021-09-21")));
        empleadoList.add(new Empleado("Julie", "Flores", "F", "Informática", "Desarrollador", new BigDecimal(1200), LocalDate.parse("2021-12-10")));
        empleadoList.add(new Empleado("Melissa", "Morocho", "F","Contabilidad", "Asistente Contable", new BigDecimal(820), LocalDate.parse("2022-05-22"), LocalDate.parse("2023-07-09"), false));
        empleadoList.add(new Empleado("Camila", "Mendez", "F", "Contabilidad", "Asistente Cuentas", new BigDecimal(860), LocalDate.parse("2020-10-01")));
        empleadoList.add(new Empleado("José", "Rodríguez", "M","Informática", "Tester QA", new BigDecimal(1100), LocalDate.parse("2021-10-01")));
        empleadoList.add(new Empleado("Esteban", "Gutierrez","M", "Talento Humano", "Reclutador", new BigDecimal(700), LocalDate.parse("2023-04-01")));
        empleadoList.add(new Empleado("María", "López","F", "Contabilidad", "Asistente Contable", new BigDecimal(840), LocalDate.parse("2020-02-20"), LocalDate.parse("2024-07-15"), false));
        empleadoList.add(new Empleado("Cecilia", "Marín","F", "Informática", "Supervisora TI", new BigDecimal(2000), LocalDate.parse("2020-04-21")));
        empleadoList.add(new Empleado("Edison", "Cáceres","M", "Informática", "Desarrollador TI", new BigDecimal(1300), LocalDate.parse("2023-07-07")));
        empleadoList.add(new Empleado("María", "Silva", "F","Contabilidad", "Asistente Contable", new BigDecimal(900), LocalDate.parse("2021-11-15"), LocalDate.parse("2022-08-09"), false));

    }
}
