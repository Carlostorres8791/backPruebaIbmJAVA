package com.backend.prueba.ibm.backendPruebaIBM.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración de CORS para permitir que el frontend Angular
 * pueda comunicarse con este backend.
 */
@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry){
                registry.addMapping("/**") // aplica a todos los endpoints
                        .allowedOrigins("http://localhost:4200") // permite tu front Angular
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // métodos permitidos
                        .allowedHeaders("*") // cabeceras permitidas
                        .allowCredentials(true); // permite credenciales si las usas (cookies, auth)

            }
        };
    }
}
