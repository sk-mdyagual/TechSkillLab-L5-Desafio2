package streams;

import resources.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class reto2 {
    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();
        loadEmpleados(empleados);


        Predicate<Empleado> inactivosEnJulio = emp ->
                !emp.getActive() &&
                        emp.getFechaSal() != null &&
                        emp.getFechaSal().getMonthValue() == 7;


        List<Empleado> resultado1 = new ArrayList<>();
        for (Empleado emp : empleados) {
            if (inactivosEnJulio.test(emp)) {
                resultado1.add(emp);
            }
        }
        System.out.println(resultado1);

        Function<List<Empleado>, Map<String, List<Empleado>>> mapaGenero = lista -> {
            Map<String, List<Empleado>> mapa = new HashMap<>();
            for (Empleado emp : lista) {
                String genero = emp.getGenero();
                mapa.putIfAbsent(genero, new ArrayList<>());
                mapa.get(genero).add(emp);
            }
            return mapa;
        };


        Map<String, List<Empleado>> resultado2 = mapaGenero.apply(empleados);
        System.out.println(resultado2);


        Function<List<Empleado>, Map<String, Double>> promedioPorDepto = lista -> {
            Map<String, List<BigDecimal>> acumulador = new HashMap<>();
            for (Empleado emp : lista) {
                String depto = emp.getDepartamento();
                acumulador.putIfAbsent(depto, new ArrayList<>());
                acumulador.get(depto).add(emp.getSalario());
            }

            Map<String, Double> promedio = new HashMap<>();
            for (Map.Entry<String, List<BigDecimal>> entry : acumulador.entrySet()) {
                List<BigDecimal> salarios = entry.getValue();
                double suma = 0;
                for (BigDecimal s : salarios) {
                    suma += s.doubleValue();
                }
                promedio.put(entry.getKey(), suma / salarios.size());
            }
            return promedio;
        };


        Map<String, Double> resultado3 = promedioPorDepto.apply(empleados);
        System.out.println(resultado3);


        Comparator<Empleado> salarioDesc = (e1, e2) -> e2.getSalario().compareTo(e1.getSalario());
        List<Empleado> resultado4 = new ArrayList<>(empleados);
        resultado4.sort(salarioDesc);


        System.out.println(resultado4);


        Consumer<List<Empleado>> empleadoMasAntiguo = lista -> {
            if (lista.isEmpty()) {
                System.out.println("No hay empleados.");
                return;
            }

            Empleado masAntiguo = lista.get(0);
            for (Empleado emp : lista) {
                if (emp.getFechaIng().isBefore(masAntiguo.getFechaIng())) {
                    masAntiguo = emp;
                }
            }
            System.out.println("Ejercicio 5: Empleado más antiguo");
            System.out.println(masAntiguo);
        };

        empleadoMasAntiguo.accept(empleados);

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
