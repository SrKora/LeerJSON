package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class App {
    public static void main( String[] args ) {
//        leerJson();
//        escribirJson();

        List<Digimon> digimones = leerDigimons();

        digimones.forEach(System.out::println);
    }

    private static void escribirJson() {
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            File folder = new File("src/main/resources");
            if (!folder.exists()) folder.mkdirs();

            File file = new File(folder, "output.json");
            mapper.writeValue(file, devolverVideojuego());  // Escribe todos los juegos a la vez
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private static void leerJson() {
            devolverVideojuego().forEach(System.out::println);
    }

    private static List<Videogame> devolverVideojuego() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try {
            return mapper.readValue(
                    new File("C:\\Users\\kora2\\Documents\\2 DAM\\AD\\LeerJSON\\src\\main\\resources\\videogames.json"),
                    new TypeReference<List<Videogame>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Digimon> leerDigimons() {
        ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create("https://digimon-api.vercel.app/api/digimon"))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            return objectMapper.readValue(respuesta.body(), new TypeReference<List<Digimon>>() {});
        } catch (Exception e) {
            System.out.println("Error en la lectura de la API de Digimon: " + e.getMessage());
            return List.of();
        }
    }
}
