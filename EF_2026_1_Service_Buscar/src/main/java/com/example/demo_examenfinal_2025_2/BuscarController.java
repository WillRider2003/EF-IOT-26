package com.example.demo_examenfinal_2025_2;

import com.example.demo_examenfinal_2025_2.entity.Employee;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MICROSERVICIO BUSCAR EMPLEADOS (service-buscar-hr) - puerto 8044.
 *
 * GET /rh/filtrarempleado/{word}/{order}
 *   word  = letra inicial (mayuscula o minuscula, da igual)
 *   order = firstname | lastname | jobtitle
 *
 * Flujo:
 *   1) Pide a service-employee-hr la lista ORDENADA por {order} (Feign) -> llega como String JSON
 *   2) Convierte ese JSON a List<Employee> con Gson
 *   3) Se queda solo con los que EMPIEZAN con la letra (sin distinguir mayusculas)
 *   4) Invierte el orden (el enunciado pide DESCENDENTE; Listar entrega ASCENDENTE)
 *   5) Convierte la lista filtrada a JSON con Gson y la retorna
 */
@RestController
public class BuscarController {

    @Autowired
    private ServiceBuscarClient serviceBuscarClient;   // Cliente Feign hacia service-employee-hr

    // (Viene en el proyecto base; no se usa en esta solucion. Sirve para envolver llamadas con circuit breaker)
    final CircuitBreakerFactory circuitBreakerFactory;

    public  BuscarController(CircuitBreakerFactory circuitBreakerFactory) {
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    @GetMapping(value="/rh/filtrarempleado/{word}/{order}",  produces="application/json")
    public String listarBuscar(@PathVariable("word") String item_a,     // item_a = letra inicial
                               @PathVariable("order") String item_b)    // item_b = campo de orden
    {
        // 1) [EXAMEN] Llamada al otro microservicio (lista ya ordenada ASC por item_b)
        String listar = serviceBuscarClient.listar(item_b);

        // 2) JSON (String) -> List<Employee>   (patron del ANEXO del enunciado)
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Employee>>() {}.getType();
        ArrayList<Employee> gsonList = gson.fromJson(listar, listType);

        // 3) Filtrado por letra inicial
        ArrayList<Employee> buscarempleado = new ArrayList<>();

        String letra = item_a.toLowerCase();    // minusculas -> la busqueda no distingue mayusculas
        String campo = item_b.toLowerCase();

        for (Employee employee : gsonList) {

            // Se elige el valor del empleado segun el campo pedido
            String valor = null;
            if (campo.equals("firstname")) {
                valor = employee.getFirstName();
            } else if (campo.equals("lastname")) {
                valor = employee.getLastName();
            } else if (campo.equals("jobtitle")) {
                valor = employee.getJob().getJobTitle();
            }

            // valor != null: first_name puede ser NULL en la BD y evitaria un NullPointerException
            // startsWith sobre minusculas = "comienza con la letra" (equivale a indexOf(...) == 0)
            if (valor != null && valor.toLowerCase().startsWith(letra)) {
                buscarempleado.add(employee);
            }
        }

        // 4) Orden DESCENDENTE (enunciado, Seccion B). Listar devuelve ASC -> basta con invertir.
        //    Si el examen pide ASCENDENTE: borrar esta linea.
        Collections.reverse(buscarempleado);

        // 5) [EXAMEN] List<Employee> -> JSON (String)
        return gson.toJson(buscarempleado);

    }
}
