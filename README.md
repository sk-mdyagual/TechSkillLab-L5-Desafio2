# Taller práctico clase 2 Programación funcional

En el presente repositorio se realiza la solución al ejercicio planteado con las respectivas evidencias. Para la realización de este ejercicio y los siguientes
se toma la decisión de crear nuevas clases las cuales se encuentran bajo el paquete `challenge`. En este se creó una nueva clase main y una nueva clase
para representar a los empleados. Ya que en el taller priorizamos la inmutabilidad se decidió utilizar un Java Record.

- [Enunciado](#enunciado)
- [Empleados inactivos fecha salida julio](#empleados-inactivos-con-fecha-de-salida-del-mes-de-julio)
- [Mapa empleados por genero](#mapa-con-clave-el-género-y-como-valor-los-empleados-que-pertenezcan-a-dicho-género)
- [Promedio salarial por departamento](#promedio-del-salario-por-departamento)
- [Empleados ordenados por salario](#empleados-ordenados-de-forma-descendente-por-salario)
- [Empleado con mayor antigüedad](#empleado-más-antiguo)

## Enunciado

Por medio de **.stream()** y **Collectors**, realiza lo siguiente:

* Encuentra a los empleados inactivos con fecha de salida del mes de **Julio**.
* Generar un mapa que almacene como **clave** el **género** y como **valor** los empleados que pertenezcan a dicho género.
* Calcula el **promedio del salario** por departamento.
* Ordena a los empleados por su **salario de forma descendente**.
* Implementa una **búsqueda del empleado con mayor antigüedad** (el que ingresó más antiguo).

### Criterios de evaluación

| Criterio                                                                                      | Puntos  |
| --------------------------------------------------------------------------------------------- | ------- |
| Actividad #1                                                                                  | 15      |
| Actividad #2                                                                                  | 15      |
| Actividad #3                                                                                  | 15      |
| Actividad #4                                                                                  | 15      |
| Actividad #5                                                                                  | 15      |
| Captura de pantalla que muestra los puntos anteriores funcionando correctamente en la consola | 25      |
| **Total**                                                                                     | **100** |

---

## Empleados inactivos con fecha de salida del mes de julio

La solución a este punto se encuentra en `MainChallenge.inactiveEmployeesWithTerminationOnMonth()`. Para este caso
se realizó la función de tal forma que reciba cualquier mes, pero para el ejemplo se dejó julio.

![Output inactivos julio](./images/output-inactive-july.png)

## Mapa con clave el género y como valor los empleados que pertenezcan a dicho género

La solución a este punto se encuentra en `MainChallenge.employeesByGender()`. En este caso al tener dudas con el enunciado
se imprimen dos cosas:

- Un mapa que tiene como valor para cada llave, la cantidad de empleados de ese género.
- Otro mapa que tiene como valor para cada llave, la lista de empleados de ese género. Para este escenario como es una lista
tan larga se imprime tanto la lista completa como una versión resumida solo con los nombres y apellidos.

![Output mapa x genero](./images/output-gender-map.png)

## Promedio del salario por departamento

La solución a este punto se encuentra en `MainChallenge.averageSalaryPerDepartment()`.

![Output promedio salario x departamento](./images/output-avg-salary-dept.png)

## Empleados ordenados de forma descendente por salario

La solución a este punto se encuentra en `MainChallenge.sortBySalary()`.

![Output ordenado salario](./images/output-salary-sorted.png)

## Empleado más antiguo

La solución a este punto se encuentra en `MainChallenge.mostSeniorEmployee()`.

![Output empleado más viejito](./images/output-most-senior.png)

## Output completo

```
==========FILTER INACTIVE AND TERMINATED ON MONTH JULY==========
Employee[name=Rene, lastName=Higuita, gender=MALE, department=DATA, position=AI Data BI Prompter, salary=17500, startDate=2025-06-01, terminationDate=2025-07-01, isActive=false, isSupervisor=false]
Employee[name=Tino, lastName=Asprilla, gender=MALE, department=ACCOUNTING, position=AI Accounting Prompt Supervisor, salary=7600, startDate=2025-04-01, terminationDate=2025-07-02, isActive=false, isSupervisor=false]

==========EMPLOYEES BY GENDER==========

----------EMPLOYEE COUNT BY GENDER----------
{FEMALE=6, MALE=8}

----------EMPLOYEES LISTED BY GENDER----------
FEMALE employees: [Employee[name=Sofia, lastName=Messi, gender=FEMALE, department=SECURITY, position=Security Analyst, salary=8500, startDate=2024-07-21, terminationDate=null, isActive=true, isSupervisor=true], Employee[name=Luisa, lastName=Benzema, gender=FEMALE, department=DATA, position=Data Analyst, salary=8200, startDate=2020-09-06, terminationDate=null, isActive=true, isSupervisor=false], Employee[name=Maria José, lastName=Yamal, gender=FEMALE, department=HUMAN_RESOURCES, position=Psychologist, salary=5500, startDate=2025-06-10, terminationDate=null, isActive=true, isSupervisor=true], Employee[name=Pepita, lastName=Falcao, gender=FEMALE, department=ACCOUNTING, position=Accountant, salary=7300, startDate=2022-09-01, terminationDate=null, isActive=true, isSupervisor=true], Employee[name=Gabriela, lastName=Rooney, gender=FEMALE, department=ACCOUNTING, position=Accountant, salary=6750, startDate=2021-09-01, terminationDate=null, isActive=true, isSupervisor=false], Employee[name=Laura, lastName=Chicharito, gender=FEMALE, department=ADMINISTRATIVE, position=CEO, salary=23000, startDate=2020-09-01, terminationDate=null, isActive=true, isSupervisor=false]]
FEMALE employees (summarized): [Sofia Messi, Luisa Benzema, Maria José Yamal, Pepita Falcao, Gabriela Rooney, Laura Chicharito]

MALE employees: [Employee[name=Gabriel, lastName=Ronaldo, gender=MALE, department=IT, position=Software Engineer, salary=10000, startDate=2024-09-01, terminationDate=null, isActive=true, isSupervisor=true], Employee[name=Pablo, lastName=Bale, gender=MALE, department=DATA, position=Data Engineer, salary=15540, startDate=2023-01-02, terminationDate=null, isActive=true, isSupervisor=true], Employee[name=Esteban, lastName=Moreno, gender=MALE, department=IT, position=Software Engineer, salary=9800, startDate=2023-09-01, terminationDate=null, isActive=true, isSupervisor=false], Employee[name=Dayro, lastName=Moreno, gender=MALE, department=IT, position=AI Prompt Engineer, salary=30000, startDate=2024-08-01, terminationDate=2024-12-31, isActive=false, isSupervisor=false], Employee[name=Rene, lastName=Higuita, gender=MALE, department=DATA, position=AI Data BI Prompter, salary=17500, startDate=2025-06-01, terminationDate=2025-07-01, isActive=false, isSupervisor=false], Employee[name=John, lastName=Mbappe, gender=MALE, department=HUMAN_RESOURCES, position=Psychologist, salary=3400, startDate=2024-08-01, terminationDate=null, isActive=true, isSupervisor=false], Employee[name=Leonel, lastName=Alvarez, gender=MALE, department=HUMAN_RESOURCES, position=AI Psychology Prompts expert, salary=1500, startDate=2025-08-01, terminationDate=2025-08-02, isActive=false, isSupervisor=false], Employee[name=Tino, lastName=Asprilla, gender=MALE, department=ACCOUNTING, position=AI Accounting Prompt Supervisor, salary=7600, startDate=2025-04-01, terminationDate=2025-07-02, isActive=false, isSupervisor=false]]
MALE employees (summarized): [Gabriel Ronaldo, Pablo Bale, Esteban Moreno, Dayro Moreno, Rene Higuita, John Mbappe, Leonel Alvarez, Tino Asprilla]


==========AVERAGE SALARY PER DEPARTMENT==========
{ADMINISTRATIVE=23000.0, DATA=13746.666666666666, ACCOUNTING=7216.666666666667, SECURITY=8500.0, HUMAN_RESOURCES=3466.6666666666665, IT=16600.0}

==========EMPLOYEES SORTED BY SALARY DESC==========
Employee[name=Dayro, lastName=Moreno, gender=MALE, department=IT, position=AI Prompt Engineer, salary=30000, startDate=2024-08-01, terminationDate=2024-12-31, isActive=false, isSupervisor=false]
Employee[name=Laura, lastName=Chicharito, gender=FEMALE, department=ADMINISTRATIVE, position=CEO, salary=23000, startDate=2020-09-01, terminationDate=null, isActive=true, isSupervisor=false]
Employee[name=Rene, lastName=Higuita, gender=MALE, department=DATA, position=AI Data BI Prompter, salary=17500, startDate=2025-06-01, terminationDate=2025-07-01, isActive=false, isSupervisor=false]
Employee[name=Pablo, lastName=Bale, gender=MALE, department=DATA, position=Data Engineer, salary=15540, startDate=2023-01-02, terminationDate=null, isActive=true, isSupervisor=true]
Employee[name=Gabriel, lastName=Ronaldo, gender=MALE, department=IT, position=Software Engineer, salary=10000, startDate=2024-09-01, terminationDate=null, isActive=true, isSupervisor=true]
Employee[name=Esteban, lastName=Moreno, gender=MALE, department=IT, position=Software Engineer, salary=9800, startDate=2023-09-01, terminationDate=null, isActive=true, isSupervisor=false]
Employee[name=Sofia, lastName=Messi, gender=FEMALE, department=SECURITY, position=Security Analyst, salary=8500, startDate=2024-07-21, terminationDate=null, isActive=true, isSupervisor=true]
Employee[name=Luisa, lastName=Benzema, gender=FEMALE, department=DATA, position=Data Analyst, salary=8200, startDate=2020-09-06, terminationDate=null, isActive=true, isSupervisor=false]
Employee[name=Tino, lastName=Asprilla, gender=MALE, department=ACCOUNTING, position=AI Accounting Prompt Supervisor, salary=7600, startDate=2025-04-01, terminationDate=2025-07-02, isActive=false, isSupervisor=false]
Employee[name=Pepita, lastName=Falcao, gender=FEMALE, department=ACCOUNTING, position=Accountant, salary=7300, startDate=2022-09-01, terminationDate=null, isActive=true, isSupervisor=true]
Employee[name=Gabriela, lastName=Rooney, gender=FEMALE, department=ACCOUNTING, position=Accountant, salary=6750, startDate=2021-09-01, terminationDate=null, isActive=true, isSupervisor=false]
Employee[name=Maria José, lastName=Yamal, gender=FEMALE, department=HUMAN_RESOURCES, position=Psychologist, salary=5500, startDate=2025-06-10, terminationDate=null, isActive=true, isSupervisor=true]
Employee[name=John, lastName=Mbappe, gender=MALE, department=HUMAN_RESOURCES, position=Psychologist, salary=3400, startDate=2024-08-01, terminationDate=null, isActive=true, isSupervisor=false]
Employee[name=Leonel, lastName=Alvarez, gender=MALE, department=HUMAN_RESOURCES, position=AI Psychology Prompts expert, salary=1500, startDate=2025-08-01, terminationDate=2025-08-02, isActive=false, isSupervisor=false]

==========MOST SENIOR EMPLOYEE==========
Employee[name=Laura, lastName=Chicharito, gender=FEMALE, department=ADMINISTRATIVE, position=CEO, salary=23000, startDate=2020-09-01, terminationDate=null, isActive=true, isSupervisor=false]
```
