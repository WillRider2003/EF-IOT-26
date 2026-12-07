package com.example.demo_examenfinal_2025_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MICROSERVICIO EMPLEADO (service-employee-hr) - puerto 8074.
 * Se registra solo en Eureka porque el pom tiene spring-cloud-starter-netflix-eureka-client
 * (no hace falta @EnableDiscoveryClient en las versiones recientes).
 */
@SpringBootApplication
public class EFListar20252Application {

    public static void main(String[] args) {
        SpringApplication.run(EFListar20252Application.class, args);
    }

}
