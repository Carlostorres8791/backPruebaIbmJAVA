package com.backend.prueba.ibm.backendPruebaIBM.model;


/**
 * Clase que representa la solicitud de login enviada desde el frontend.
 * Contiene el usuario y la contraseña que serán validados por el backend.
 */
public class BackendRequest {

    private String user;
    private String password;

    public BackendRequest() {
    }

    public BackendRequest(String user, String password) {
        this.user = user;
        this.password = password;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
