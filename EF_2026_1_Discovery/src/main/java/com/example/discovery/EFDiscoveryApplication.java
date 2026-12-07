package com.example.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * DISCOVERY (servidor Eureka) - puerto 8761.
 *
 * Es el "directorio telefonico" de la arquitectura: cada microservicio se registra aqui
 * con su nombre (spring.application.name) y el Gateway / Feign lo ubican por ese nombre.
 *
 * Panel web: http://localhost:8761
 * IMPORTANTE: es lo PRIMERO que se debe levantar.
 */
@SpringBootApplication
@EnableEurekaServer   // [EXAMEN] Anotacion que activa el servidor Eureka
public class EFDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(EFDiscoveryApplication.class, args);
    }

}
