package com.example.APIuno.models;

import java.time.LocalDateTime;

public class Usuario {
// id int
    // nombre sting
    // fecha nacimineto localdate
    // correo
    // contraseña
    // pais (string) ENUM
    // region
    private Integer id;
    private String userName;
    private String email;
    private String password;
    private LocalDateTime birthDate;
    private String country;
    private  String region;

    public Usuario() {
    }

    public Usuario(Integer id, String userName, String email, String password, LocalDateTime birthDate, String country, String region) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.birthDate = birthDate;
        this.country = country;
        this.region = region;
    }

    public Integer getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public String getCountry() {
        return country;
    }

    public String getRegion() {
        return region;
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}
