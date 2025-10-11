package streams;


import resources.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

class StreamTaller2 {

    public static void main(String[] args){
        List<Empleado> empleados = new ArrayList<>();
        loadEmpleados2(empleados);

        /**
         * Empleados inactivos con fecha de salidd en el mes de julio
         */
        List<Empleado> emplOff = empleados.stream()
                .filter(emp -> emp.getActive().equals(Boolean.FALSE))
                .filter(emp -> emp.getFechaSal().getMonth() == Month.JULY)
                .collect(Collectors.toList());

        System.out.println("---- Empleados inactivos con fecha de salida en el mes de julio ----");
        emplOff.forEach(System.out::println);

        /**
         * Generar un mapa que almacene como clave el género y como valor los empleados que pertenezcan a dicho género
         */
        Map<String, List<Empleado>> generoEmp = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getGenero));

        System.out.println("---- Empleados por Género ----");
        generoEmp.forEach((genero, lista) -> {
            System.out.println("Género: " + genero + "\n" + lista);
        });

        /**
         * Promedio de salario por departamento
         */
        Map<String, Double> salarioDepto = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.averagingDouble(emp -> emp.getSalario().doubleValue())
                ));

        System.out.println("---- Promedio de salario por departamento ----");
        salarioDepto.forEach((depto, salarioProm) -> {
            System.out.println("Departamento: " + depto + " - Salario promedio: " + salarioProm);
        });

        /**
         * Ordena a los empleados por su salario de forma descendente
         */
        List<Empleado> salarioEmpl = empleados.stream()
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .collect(Collectors.toList());

        System.out.println("---- Empleados por su salario de forma descendente ----");
        salarioEmpl.forEach(System.out::println);

        /**
         * Empleado con mayor antigüedad
         */
        Optional<Empleado> emplAntiguo = empleados.stream()
                .filter(emp -> emp.getActive().equals(Boolean.TRUE))
                .min(Comparator.comparing(Empleado::getFechaIng));

        System.out.println("---- Empleado con mayor antigüedad ----");
        emplAntiguo.ifPresent(System.out::println);
    }

    public static void loadEmpleados2(List<Empleado> empleadoList){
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
