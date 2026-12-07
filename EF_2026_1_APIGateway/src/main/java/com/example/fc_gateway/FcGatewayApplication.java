package com.example.fc_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API GATEWAY - puerto 8080. Unico punto de entrada: el cliente llama a http://localhost:8080/api/...
 * Las rutas se definen en application.yml (no hay codigo Java extra). Resuelve los servicios via Eureka.
 */
@SpringBootApplication
public class FcGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(FcGatewayApplication.class, args);
    }

}
