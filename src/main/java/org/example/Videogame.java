package org.example;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Arrays;


public class Videogame {
    @JsonProperty("title")
    String titulo;
    @JsonProperty("platform")
    Platform plataforma;
    @JsonProperty("genre")
    String genero;
    @JsonProperty("developers")
    Developers[] desarrolladores;
    @JsonProperty("releaseDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate fechaLanzamiento;
    @JsonProperty("reviews")
    Review[] reviews;

    public Videogame(String titulo, Platform plataforma, String genero, Developers[] desarrolladores, LocalDate fechaLanzamiento, Review[] reviews) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.desarrolladores = desarrolladores;
        this.fechaLanzamiento = fechaLanzamiento;
        this.reviews = reviews;
    }

    public Videogame() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Platform getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(Platform plataforma) {
        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Developers[] getDesarrolladores() {
        return desarrolladores;
    }

    public void setDesarrolladores(Developers[] desarrolladores) {
        this.desarrolladores = desarrolladores;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Review[] getReviews() {
        return reviews;
    }

    public void setReviews(Review[] reviews) {
        this.reviews = reviews;
    }

    public static class Developers {
        String name;
        String country;

        public Developers(String name, String country) {
            this.name = name;
            this.country = country;
        }

        public Developers() {
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        @Override
        public String toString() {
            return "Developer\n name: " + this.name + " country: " + this.country;
        }
    }

    public static class Review {
        String comment;
        LocalDate date;
        int rating;

        public Review(String comment, LocalDate date, int rating) {
            this.comment = comment;
            this.date = date;
            this.rating = rating;
        }

        public Review() {
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public int getRating() {
            return rating;
        }

        public void setRating(int rating) {
            this.rating = rating;
        }

        @Override
        public String toString() {
            return "Review \n date: " + date + ", rating: " + rating + ", comment: " + comment;
        }
    }

    public static class Platform {
        String name;
        String manufacturer;

        public Platform(String name, String manufacturer) {
            this.name = name;
            this.manufacturer = manufacturer;
        }

        public Platform() {
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getManufacturer() {
            return manufacturer;
        }

        public void setManufaturer(String manufacturer) {
            this.manufacturer = manufacturer;
        }

        @Override
        public String toString() {
            return "Platforma:\n name: " + name + " , manufacturer: " + manufacturer;
        }
    }

    @Override
    public String toString() {
        return "Videogame" +
                "\n  Titulo=" + titulo +
                ",\n  " + plataforma +
                ",\n  Genero=" + genero +
                ",\n  Desarrolladores=" + Arrays.toString(desarrolladores) +
                ",\n  Fecha de lanzamiento=" + fechaLanzamiento +
                ",\n  Reviews=" + Arrays.toString(reviews);
    }
}

