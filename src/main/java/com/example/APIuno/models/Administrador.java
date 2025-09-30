package com.example.APIuno.models;

public class Administrador {

    private Integer id;
    private String position;
    private Integer timeExperience;
    private String expeciality;

    public Administrador() {
    }

    public Administrador(Integer id, String position, Integer timeExperience, String expeciality) {
        this.id = id;
        this.position = position;
        this.timeExperience = timeExperience;
        this.expeciality = expeciality;
    }

    public Integer getId() {
        return id;
    }

    public String getPosition() {
        return position;
    }

    public Integer getTimeExperience() {
        return timeExperience;
    }

    public String getExpeciality() {
        return expeciality;
    }

    
    public void setId(Integer id) {
        this.id = id;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setTimeExperience(Integer timeExperience) {
        this.timeExperience = timeExperience;
    }

    public void setExpeciality(String expeciality) {
        this.expeciality = expeciality;
    }
}
