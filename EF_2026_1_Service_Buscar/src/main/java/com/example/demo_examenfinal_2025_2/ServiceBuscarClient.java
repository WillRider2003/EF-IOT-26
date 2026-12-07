package com.example.demo_examenfinal_2025_2;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * CLIENTE FEIGN: interfaz que representa al microservicio "service-employee-hr".
 * Feign genera la implementacion HTTP solo; Eureka resuelve el host/puerto real por el nombre.
 *
 * Reglas para no equivocarse:
 *  - name  = spring.application.name del OTRO microservicio (service-employee-hr), tal cual en Eureka.
 *  - @GetMapping = la ruta del OTRO microservicio (/rh/empleado/ordenarpor/{ordercolum}).
 *  - Se retorna String (JSON crudo) y luego se convierte con Gson en el controlador.
 *  - Es una INTERFAZ (no "class") y en @PathVariable hay que poner el nombre entre comillas.
 */
@FeignClient(name = "service-employee-hr")   // [EXAMEN] nombre de la app de Listar
public interface ServiceBuscarClient {       // [EXAMEN] faltaba la palabra "interface"

    // Llama a: GET http://service-employee-hr/rh/empleado/ordenarpor/{ordercolum}
    @GetMapping("/rh/empleado/ordenarpor/{ordercolum}")   // [EXAMEN] ruta del servicio Listar
    String listar(@PathVariable("ordercolum") String ordercolum);

}
