package org.animalshelter;

public class Main {
    public static void main(String[] args) {
        DogAPIClient api = new DogAPIClient();
        for (String breed : api.getBreeds()) {
            System.out.println(breed);
        }
    }
}
