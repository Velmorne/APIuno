package com.example.APIuno.models;

public class Jugador {

    private Integer id;
    private Integer hoursPlayed;
    private String clasification;
    private String description;
    private String photograph;

    public Jugador() {
    }

    public Jugador(Integer id, Integer hoursPlayed, String clasification, String description, String photograph) {
        this.id = id;
        this.hoursPlayed = hoursPlayed;
        this.clasification = clasification;
        this.description = description;
        this.photograph = photograph;
    }

    public Integer getId() {
        return id;
    }

    public Integer getHoursPlayed() {
        return hoursPlayed;
    }

    public String getClasification() {
        return clasification;
    }

    public String getDescription() {
        return description;
    }

    public String getPhotograph() {
        return photograph;
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public void setHoursPlayed(Integer hoursPlayed) {
        this.hoursPlayed = hoursPlayed;
    }

    public void setClasification(String clasification) {
        this.clasification = clasification;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPhotograph(String photograph) {
        this.photograph = photograph;
    }
}
