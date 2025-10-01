package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Digimon {
    @JsonProperty("name")
    String nombre;
    @JsonProperty("img")
    String img;
    @JsonProperty("level")
    String level;

    public Digimon(String nombre, String img, String level) {
        this.nombre = nombre;
        this.img = img;
        this.level = level;
    }

    public Digimon() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return nombre + " " + img + " " + level;
    }
}
