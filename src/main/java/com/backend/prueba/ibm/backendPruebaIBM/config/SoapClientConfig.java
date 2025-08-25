package com.backend.prueba.ibm.backendPruebaIBM.config;

import com.backend.prueba.ibm.backendPruebaIBM.soap.HttpSoapAuthClient;
import com.backend.prueba.ibm.backendPruebaIBM.soap.MockSoapAuthClient;
import com.backend.prueba.ibm.backendPruebaIBM.soap.SoapAuthClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración del cliente SOAP.
 * Permite elegir entre un cliente mock (local) o un cliente HTTP real.
 */
@Configuration
public class SoapClientConfig {

    // Parámetro que define si se usa el cliente mock o el cliente HTTP real
    @Value("${app.soap.mode:mock}") // Valores posibles: mock | http
    private String mode;

    // URL del servicio SOAP real, solo usada si mode=http
    @Value("${app.soap.url:http://webhost:8085/back/auth}")
    private String soapUrl;

    @Bean
    public SoapAuthClient soapAuthClient(MockSoapAuthClient mock, HttpSoapAuthClient http) {
        if ("http".equalsIgnoreCase(mode)) {
            // Configura el cliente HTTP con la URL real
            http.setSoapUrl(soapUrl);
            return http;
        }
        // Por defecto o si mode=mock, se devuelve el cliente mock
        return mock;
    }
}
