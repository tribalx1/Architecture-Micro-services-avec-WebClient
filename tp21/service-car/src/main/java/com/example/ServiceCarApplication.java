package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale du microservice Car pour le TP21.
 * Démarre le service de gestion des voitures.
 */
@SpringBootApplication
public class ServiceCarApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServiceCarApplication.class, args);
    }
}
