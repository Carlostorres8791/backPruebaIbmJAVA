package com.backend.prueba.ibm.backendPruebaIBM.service;

import com.backend.prueba.ibm.backendPruebaIBM.model.BackendRequest;
import com.backend.prueba.ibm.backendPruebaIBM.model.BackendResponse;
import com.backend.prueba.ibm.backendPruebaIBM.soap.SoapAuthClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


/**
 * Servicio encargado de la autenticación de usuarios.
 * Encapsula la lógica de llamada al cliente SOAP y maneja la creación de la respuesta.
 */
@Service
public class AuthService {

        // Logger para registrar eventos importantes
        private static final Logger log = LoggerFactory.getLogger(AuthService.class);

        // Cliente SOAP para realizar la autenticación
        private final SoapAuthClient soapClient;

        // Constructor con inyección de dependencias del cliente SOAP
        public AuthService(SoapAuthClient soapClient) {
            this.soapClient = soapClient;
        }

    /**
     * Método que realiza la autenticación del usuario mediante SOAP.
     *
     * @param request Contiene usuario y contraseña enviados desde el frontend.
     * @return BackendResponse con los datos del usuario si la autenticación fue exitosa,
     *         o con valores por defecto si ocurrió un error o el login falló.
     */
    public BackendResponse authenticate(BackendRequest request){
        try {
            // Log del intento de autenticación
            log.info("AuthService.authenticate user='{}'", request.getUser());

            // Llamada al cliente SOAP
            SoapAuthClient.SoapAuthResponse response = soapClient.authenticate(request.getUser(), request.getPassword());

            // Determinar si el login fue exitoso
            boolean success = (response.resultCode == 0);

            // Log del resultado de la autenticación
            log.info("Resultado autenticación para '{}': resultCode={}", request.getUser(), response.resultCode);

            // Construcción y retorno del BackendResponse
            return new BackendResponse(
                    response.resultCode,
                    response.firstName,
                    response.lastName,
                    response.age,
                    response.profilePhotoBase64,
                    response.videoId,
                    success
            );
        } catch (Exception e) {
            // Log del error ocurrido durante la llamada SOAP
            log.error("Error llamando al SOAP: '{}': {}", request.getUser(), e.getMessage(), e);
            // Retornar respuesta controlada en caso de error
            return new BackendResponse(1, null, null, 0, null, null, false);
        }
    }
}
