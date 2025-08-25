package com.backend.prueba.ibm.backendPruebaIBM.soap;


/**
 * Interfaz que define la comunicación con un servicio SOAP de autenticación.
 * Se puede implementar un cliente real o un mock para pruebas.
 */
public interface SoapAuthClient {

    /**
     * Clase interna que representa la respuesta de autenticación
     * obtenida del servicio SOAP.
     */
    class SoapAuthResponse{
        public int resultCode;
        public String firstName;
        public String lastName;
        public int age;
        public String profilePhotoBase64;
        public String videoId;

        public SoapAuthResponse(int resultCode, String firstName, String lastName, int age,
                                String profilePhotoBase64, String videoId) {
            this.resultCode = resultCode;
            this.firstName = firstName;
            this.lastName = lastName;
            this.age = age;
            this.profilePhotoBase64 = profilePhotoBase64;
            this.videoId = videoId;
        }
    }

    /**
     * Método que autentica un usuario mediante el servicio SOAP.
     *
     * @param user     Nombre de usuario
     * @param password Contraseña
     * @return SoapAuthResponse con información del usuario y resultado
     * @throws Exception si ocurre un error en la comunicación SOAP
     */
    SoapAuthResponse authenticate(String user, String password) throws Exception;
}
