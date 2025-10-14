import resources.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        loadEmpleados(empleados);

        // 1) Inactivos con fecha de salida en JULIO
        List<Empleado> inactivosJulio = empleados.stream()
                .filter(e -> !e.getActive())
                .filter(e -> e.getFechaSal() != null && e.getFechaSal().getMonth() == Month.JULY)
                .toList();

        // 2) Mapa: género -> empleados
        Map<String, List<Empleado>> porGenero = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getGenero));

        // 3) Promedio salario por departamento (double para simpleza)
        Map<String, Double> promedioSalarioPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.averagingDouble(e -> e.getSalario().doubleValue())
                ));

        // 4) Empleados ordenados por salario DESC
        List<Empleado> porSalarioDesc = empleados.stream()
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .toList();

        // 5) Empleado con mayor antigüedad (fecha de ingreso más antigua)
        Optional<Empleado> masAntiguo = empleados.stream()
                .min(Comparator.comparing(Empleado::getFechaIng));

        // --- Salidas simples a consola ---
        System.out.println("1) Inactivos con salida en JULIO:");
        inactivosJulio.forEach(e -> System.out.printf("   - %s %s (%s)\n", e.getNombre(), e.getApellido(), e.getFechaSal()));

        System.out.println("\n2) Empleados por género:");
        porGenero.forEach((genero, lista) ->
                System.out.printf("   %s: %d empleados\n", genero, lista.size())
        );

        System.out.println("\n3) Promedio de salario por departamento:");
        promedioSalarioPorDepto.forEach((dept, avg) ->
                System.out.printf("   %s: %.2f\n", dept, avg)
        );

        System.out.println("\n4) Empleados por salario DESC:");
        porSalarioDesc.forEach(e ->
                System.out.printf("   - %s %s: %s\n", e.getNombre(), e.getApellido(), e.getSalario())
        );

        System.out.println("\n5) Empleado con mayor antigüedad:");
        masAntiguo.ifPresent(e ->
                System.out.printf("   - %s %s (Ingreso: %s)\n", e.getNombre(), e.getApellido(), e.getSalario())
        );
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