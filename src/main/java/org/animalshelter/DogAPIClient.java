package org.animalshelter;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;

public class DogAPIClient {
    HttpClient http = HttpClient.newHttpClient();
    private static final String DEFAULT_IMAGE = "/org/animalshelter/Poteposten_icon_create_animal.png";

    public HashMap<String, Animal> getBreeds() {
        HashMap<String, Animal> breedMap = new HashMap<>();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.thedogapi.com/v1/breeds"))
                .header("x-api-key", System.getenv("API_KEY"))
                .build();
        String body;
        try {
            body = http.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        JSONArray items = new JSONArray(body);
        for(int i = 0; i < items.length(); i++) {
            JSONObject j = items.getJSONObject(i);
            String breed = j.getString("name");
            String description = j.getString("description");
            String imageUrl = j.getJSONObject("image").getString("url");
            breedMap.put(breed, new Dog(breed, imageUrl, description));
        }
        return breedMap;
    }


    public String getImageUrl(String breed) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.thedogapi.com/v1/breeds"))
                .header("x-api-key", System.getenv("API_KEY"))
                .build();
        String body;
        try {
            body = http.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        JSONArray items = new JSONArray(body);
        for (int i = 0; i < items.length(); i++) {
            JSONObject j = items.getJSONObject(i);
            if (j.getString("name").equals(breed)) {
                String image = j.getJSONObject("image").getString("url");
                return image;
            }
        }
        return DEFAULT_IMAGE;
    }



}