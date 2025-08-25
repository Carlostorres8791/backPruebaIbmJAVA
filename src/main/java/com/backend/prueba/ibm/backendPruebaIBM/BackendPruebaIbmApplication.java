package com.backend.prueba.ibm.backendPruebaIBM;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

/**
 * Clase principal de la aplicación Spring Boot.
 * Arranca el backend y asegura que exista la carpeta de logs.
 */
@SpringBootApplication
public class BackendPruebaIbmApplication {

	public static void main(String[] args) {
        // Crea la carpeta "logs" en el directorio raíz del proyecto
        // para almacenar los archivos de log generados por logback o SLF4J
        new File("logs").mkdirs();

        // Arranca la aplicación Spring Boot
        SpringApplication.run(BackendPruebaIbmApplication.class, args);
	}

}
