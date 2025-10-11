import resources.Empleado;

import java.math.BigDecimal;
import java.math.MathContext;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        loadEmpleados(empleados);

        //////////////////////////////////////////////////////////////////////////////////////////////
        //Actividad 1
        //Listar los empleados inactivos con fecha de salida del mes de julio
        List<Empleado> listEmpleados = empleados.stream()
                .filter(e -> e.getActive().equals(false) && e.getFechaSal().getMonth().equals(Month.JULY))
                .collect(Collectors.toList());
        //Impresión
        System.out.println("=== Lista de Empleados Inactivos con Fecha de Salida en el mes de julio ===");
        listEmpleados.forEach(e -> System.out.println("Empleado: " + e.getNombre() + " " + e.getApellido() +
                " - Estado: " + e.getActive() + " - Fecha de Salida: " + e.getFechaSal()));

        //////////////////////////////////////////////////////////////////////////////////////////////
        //Actividad 2
        //Generar un mapa que almacene como clave el género y como valor los empleados que pertenezcan a dicho género
        Map<String, List<Empleado>> mapaEmpleadosPorGenero = empleados.stream()
                .collect(Collectors.groupingBy(e -> e.getGenero()));


        System.out.println("=== Mapa Clave: Género - Valor: Listado de Empleados que pertenecen a dicho género  ===");
        mapaEmpleadosPorGenero.forEach((genero, listaEmpleadosPorGenero) -> {
            System.out.println("Género: " + genero);
            listaEmpleadosPorGenero.forEach(e ->
                    System.out.println("Empleado: " + e.getNombre() + e.getApellido())
            );
            System.out.println();
        });

        //////////////////////////////////////////////////////////////////////////////////////////////
        //Actividad Número 3
        //Calcular el salario promedio por departamento.
        Map<String, Double> mapaSalarioPromedioPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartamento(), Collectors.averagingDouble(e -> e.getSalario().doubleValue())));

        System.out.println("=== Mapa Clave: Departamento - Valor: Salario Promedio  ===");
        mapaSalarioPromedioPorDepartamento.forEach((departamento, salarioPromedio) -> {
            System.out.println("Departamento: " + departamento + " - Salario Promedio: " + String.format("%.2f", salarioPromedio));
            System.out.println();
        });

        //////////////////////////////////////////////////////////////////////////////////////////////
        //Actividad Número 4
        //Ordenar a los empleados por su salario en forma descendente
        List<Empleado> listEmpleadosOrdenadosPorSalario = empleados.stream()
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        //Impresión
        System.out.println("=== Lista de Empleados Ordenados por Salario de Forma Descendente  ===");
        listEmpleadosOrdenadosPorSalario.forEach(e -> System.out.println("Empleado: " + e.getNombre() + " " + e.getApellido() +
                        " - Departamento: " + e.getDepartamento() + " - Cargo: " + e.getCargo() + " - Salario: " + e.getSalario()));

        //////////////////////////////////////////////////////////////////////////////////////////////
        //Actividad Número 5
        //Implementar Búsqueda del Empleado con Mayor Antigüedad
        Empleado empleadoMayorAntiguedad = empleados.stream()
                .min(Comparator.comparing(Empleado::getFechaIng))
                        .get();

        System.out.println("=== Empleado con Mayor Antiguedad  ===");
        System.out.println("Empleado: " + empleadoMayorAntiguedad.getNombre() + " " + empleadoMayorAntiguedad.getApellido() +
                " - Departamento: " + empleadoMayorAntiguedad.getDepartamento() + " - Cargo: " + empleadoMayorAntiguedad.getCargo() +
                " - Fecha de Ingreso: " + empleadoMayorAntiguedad.getFechaIng());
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