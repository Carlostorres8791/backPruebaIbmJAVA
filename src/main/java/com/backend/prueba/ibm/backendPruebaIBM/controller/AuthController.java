package com.backend.prueba.ibm.backendPruebaIBM.controller;


import com.backend.prueba.ibm.backendPruebaIBM.model.BackendRequest;
import com.backend.prueba.ibm.backendPruebaIBM.model.BackendResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.backend.prueba.ibm.backendPruebaIBM.service.AuthService;

/**
 * Controlador REST encargado de manejar las peticiones de autenticación
 * enviadas desde el frontend.
 */
@RestController
@RequestMapping("/api/auth") // Ruta base para todos los endpoints de autenticación
public class AuthController {

    // Logger para registrar información de eventos importantes (login, errores, etc.)
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    // Servicio que contiene la lógica de autenticación
    @Autowired
    private AuthService authService;

    // Constructor con inyección de dependencias
    public AuthController(AuthService authService){
        this.authService= authService;
    }

    /**
     * Endpoint POST /api/auth/login
     * Recibe un objeto BackendRequest con usuario y contraseña, llama al servicio
     * de autenticación y devuelve un BackendResponse con el resultado.
     *
     * @param request Contiene el usuario y la contraseña enviados desde el frontend.
     * @return BackendResponse con datos del usuario si el login fue exitoso,
     *         o con valores por defecto si falló.
     */

    @PostMapping("/login")
    public BackendResponse login(@RequestBody BackendRequest request){

        // Log del intento de login
        log.info("Intento de login para el usuario. {}", request.getUser());

        // Llamada al servicio de autenticación
        BackendResponse response = authService.authenticate(request);

        // Log según el resultado de la autenticación
        if(response.isSuccess()){
            log.info("Login Exitoso para usuario: {}",request.getUser());
        }else{
            log.warn("Login Fallido para usuario: {}", request.getUser());
        }

        // Retornar la respuesta al frontend
        return response;
    }
}
