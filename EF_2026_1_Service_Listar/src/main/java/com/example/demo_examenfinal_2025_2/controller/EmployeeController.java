package com.example.demo_examenfinal_2025_2.controller;

import com.example.demo_examenfinal_2025_2.entity.Employee;
import com.example.demo_examenfinal_2025_2.repository.EmployeeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * MICROSERVICIO DE EMPLEADO (service-employee-hr) - puerto 8074.
 * Ruta base: /rh/empleado
 *
 * Endpoints (los 4 del enunciado):
 *   GET  /rh/empleado/                         -> lista todos los empleados
 *   GET  /rh/empleado/ordenarpor/{ordercolum}  -> lista ordenada ASC por firstname | lastname | jobtitle
 *   GET  /rh/empleado/{id}                     -> info de un empleado
 *   POST /rh/empleado                          -> registra un empleado (body JSON)
 */
@RestController                      // [EXAMEN] Controlador REST: todo lo que retorna se serializa a JSON
@RequestMapping("/rh/empleado")      // [EXAMEN] Prefijo comun de TODOS los metodos de esta clase
public class EmployeeController {

    // Repositorio JPA inyectado por constructor (no hace falta @Autowired)
    final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ---------------------------------------------------------------------------------
    // 2. LISTAR ORDENADO POR CAMPO  ->  GET /rh/empleado/ordenarpor/{ordercolum}
    // ---------------------------------------------------------------------------------
    @GetMapping(value = "/ordenarpor/{ordercolum}", produces = "application/json")
    public List<Employee> listaEmpleados(@PathVariable("ordercolum") String ordercolum)  // [EXAMEN] @PathVariable
    {
        // Se traduce el valor de la URL al NOMBRE DEL ATRIBUTO de la entidad Employee
        // (Sort.by trabaja con atributos Java, no con columnas SQL)
        if (ordercolum.toLowerCase().equals("firstname")) {
            ordercolum = "firstName";
        } else if (ordercolum.toLowerCase().equals("lastname")) {
            ordercolum = "lastName";
        } else if (ordercolum.toLowerCase().equals("jobtitle")) {
            ordercolum = "jobID.jobTitle";   // atributo anidado: Employee.jobID -> Job.jobTitle
        }
        // [EXAMEN] findAll(Sort) -> JpaRepository ya trae este metodo, no hay que crearlo
        return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, ordercolum));
    }

    // ---------------------------------------------------------------------------------
    // 1. LISTAR TODOS  ->  GET /rh/empleado/   (y tambien sin la barra final)
    // ---------------------------------------------------------------------------------
    @GetMapping(value = {"", "/"}, produces = "application/json")
    public List<Employee> listEmpleados()
    {
        return employeeRepository.findAll();   // [EXAMEN] findAll() sin parametros
    }

    // ---------------------------------------------------------------------------------
    // 3. INFO DE UN EMPLEADO  ->  GET /rh/empleado/{id}
    // ---------------------------------------------------------------------------------
    @GetMapping(value = "/{id}", produces = "application/json")
    public Employee infoEmpleados(@PathVariable("id") Integer id)   // [EXAMEN] @PathVariable
    {
        // findById retorna Optional<Employee>; .get() lo desempaqueta
        // (si el id no existe lanza NoSuchElementException -> HTTP 500)
        return employeeRepository.findById(id).get();
    }

    // ---------------------------------------------------------------------------------
    // 4. REGISTRAR EMPLEADO  ->  POST /rh/empleado   (body JSON)
    // ---------------------------------------------------------------------------------
    // Ejemplo de body: {"id":210,"firstName":"Jean","lastName":"Picard",
    //                   "jobID":{"id":"FI_ACCOUNT"},"email":"JPICARD","phoneNumber":"515.124.4567"}
    @PostMapping(value = {"", "/"}, consumes = "application/json", produces = "application/json")
    public ResponseEntity<HashMap<String, Object>> agregarEmpleado(
            @RequestBody Employee newEmployee) {
        employeeRepository.save(newEmployee);
        HashMap<String, Object> responseJson = new HashMap<>();
        responseJson.put("id", newEmployee.getId());   // El enunciado pide responder solo {"id": 210}
        // NOTA: este codigo base responde 201 CREATED; el enunciado dice "HTTP 200 OK".
        // Si el examen exige 200 -> cambiar a: ResponseEntity.status(HttpStatus.OK) o ResponseEntity.ok(...)
        return ResponseEntity.status(HttpStatus.CREATED).body(responseJson);
    }

}
