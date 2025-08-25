package com.backend.prueba.ibm.backendPruebaIBM.model;

/**
 * Clase que representa la respuesta del backend después de intentar un login.
 * Contiene información del usuario y un indicador de éxito.
 */
public class BackendResponse {
    private int resultCode;
    private String firstName;
    private String lastName;
    private int age;
    private String profilePhoto;
    private String video;
    private boolean success;

    public BackendResponse() {
    }

    public BackendResponse(int resultCode, String firstName, String lastName, int age, String profilePhoto, String video, boolean success) {
        this.resultCode = resultCode;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.profilePhoto = profilePhoto;
        this.video = video;
        this.success = success;
    }

    public int getResultCode() {
        return resultCode;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getProfilePhoto() {
        return profilePhoto;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
