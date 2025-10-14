package resources;

import java.util.*;
import java.util.stream.Collectors;

public class EmpleadoService {
    private List<Empleado> empleados;

    public EmpleadoService(List<Empleado> empleados) {
        this.empleados = empleados;
    }

    // 1. Empleados inactivos con fecha de salida en Julio
    public List<Empleado> obtenerInactivosJulio() {
        return empleados.stream()
            .filter(e -> !e.getActive() && e.getFechaSal() != null && e.getFechaSal().getMonthValue() == 7)
            .collect(Collectors.toList());
    }

    // 2. Mapa de género a empleados
    public Map<String, List<Empleado>> obtenerEmpleadosPorGenero() {
        return empleados.stream()
            .collect(Collectors.groupingBy(Empleado::getGenero));
    }

    // 3. Promedio de salario por departamento
    public Map<String, Double> obtenerPromedioSalarioPorDepartamento() {
        return empleados.stream()
            .collect(Collectors.groupingBy(
                Empleado::getDepartamento,
                Collectors.averagingDouble(e -> e.getSalario().doubleValue())
            ));
    }

    // 4. Ordenar empleados por salario descendente
    public List<Empleado> obtenerEmpleadosOrdenadosPorSalarioDesc() {
        return empleados.stream()
            .sorted(Comparator.comparing(Empleado::getSalario).reversed())
            .collect(Collectors.toList());
    }

    // 5. Empleado con mayor antigüedad
    public Optional<Empleado> obtenerEmpleadoMasAntiguo() {
        return empleados.stream()
            .min(Comparator.comparing(Empleado::getFechaIng));
    }
}

