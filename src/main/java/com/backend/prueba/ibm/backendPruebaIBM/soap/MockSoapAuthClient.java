package com.backend.prueba.ibm.backendPruebaIBM.soap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

/**
 * Implementación mock del cliente SOAP.
 * Sirve para pruebas sin necesidad de un servicio real.
 */
@Component
@Primary
public class MockSoapAuthClient implements SoapAuthClient {
    private static final Logger log = LoggerFactory.getLogger(MockSoapAuthClient.class);

    // archivo de foto en base64 para tener “foto” real pero liviana
    private static final String TINY_PNG_BASE64 =
            "iVBORw0KGgoAAAANSUhEUgAAAGQAAABkCAYAAABw4pVUAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAGXRFWHRTb2Z0" +
                    "d2FyZQBQYWludC5ORVQgNC4wLjEyMNCbdkAAAAZdEVYdENvbW1lbnQAQ3JlYXRlZCB3aXRoIEdJTVBXgQ4XAAAB" +
                    "7klEQVR4nO3YQQ6CMBRA0X//r0qgAzUwP4vhSTslGki8S6Fh9xq9f2n19fQIQIECBAgQIAAAQIECBAgQIAAAQIEC" +
                    "BAgQIAAAQIECBAn4BClwF5jZtb+q7BfE3B6j6v5+t4fRcgQIECAAAECBAgQIECAAAECBAgQIECAAAECBAgQIECAA" +
                    "AECBAgQIECAwH4C+qAa0J/MH5N7x0R+gXnfo2y2J2dP0IQIECBAgAABAgQIECBAgAABAgQIECBAgAABAgQIECBAgA" +
                    "ABAgQIECBAgMC/gJYk5yHtzWDFj3+gAAAABJRU5ErkJggg==";



    @Override
    public SoapAuthResponse authenticate(String user, String password) {
        log.info("[MOCK SOAP] Autenticando user='{}'", user);

        String base64Image = null;

        try {
            // Leer la foto desde resources y convertir a Base64
            byte[] fileContent = Files.readAllBytes(Paths.get("src/main/resources/carlos2.jpeg"));
            base64Image = Base64.getEncoder().encodeToString(fileContent);
        } catch (Exception e) {
            log.error("Error al leer la foto", e);
        }


        // Mock de autenticación
        if ("admin".equals(user) && "1234".equals(password)) {
            return new SoapAuthResponse(
                    0,                // resultCode 0 = OK
                    "Carlos",
                    "Torres",
                    37,
                    base64Image,
                    "5Mv5xoz08Mo"     // un id de YouTube de ejemplo
            );
        } else {
            return new SoapAuthResponse(
                    1, null, null, 0, null, null
            );
        }
    }

}
