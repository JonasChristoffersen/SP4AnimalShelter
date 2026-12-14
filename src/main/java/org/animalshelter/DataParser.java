package org.animalshelter;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class DataParser {

    public HashMap<String, Employee> rsToEmployeeMap(ResultSet rs) {

        HashMap<String, Employee> employeeMap = new HashMap<>();

        while (true) {
            try {
                if (!rs.next()) break;

                String username = rs.getString("username");
                String name = rs.getString("name");
                String password = rs.getString("password");
                int employeeID = rs.getInt("employee_id");
                boolean isAdmin = rs.getBoolean("is_admin");

                employeeMap.put(username, new Employee(name,employeeID,username,password, isAdmin));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return employeeMap;
    }

    public String[] animalToStringArray(Animal animal) {
        return new String[]{animal.getName(),
                animal.getBreed(),
                animal.getImagePath(),
                animal.getSpecies(),
                String.valueOf(animal.getAnimalID()),
                String.valueOf(animal.getCheckIn()),
                String.valueOf(animal.getAge()),
                String.valueOf(animal.getWeight()),
                String.valueOf(animal.getIsChildFriendly()),
                animal.getDescription()};

    }

    public String[] cageToStringArray(Cage cage) {
        String occupiedBy = null;
        if (cage.getOccupiedBy() != null) {
            occupiedBy = String.valueOf(cage.getOccupiedBy().getAnimalID());
        }
        return new String[]{String.valueOf(cage.getCageID()),
                String.valueOf(cage.getIsAvailable()),
                occupiedBy};
    }

    public String[] cageToStringSave(Cage cage) {
        return new String[]{
                String.valueOf(cage.getCageID()),
                cage.getCageSize(),
                cage.getCageType(),
                String.valueOf(cage.getIsAvailable()),
                String.valueOf(cage.getOccupiedBy())};
    }

    public ArrayList<Animal> rsToAnimalList(ResultSet rs) {
        ArrayList<Animal> animals = new ArrayList<>();
        while (true) {
            try {
                if (!rs.next()) break;

                String name = rs.getString("name");
                int age = rs.getInt("age");
                LocalDate date = rs.getDate("check_in_date").toLocalDate();
                double weight = rs.getFloat("weight");
                boolean isChildFriendly = rs.getBoolean("is_child_friendly");
                String breed = rs.getString("breed");
                String species = rs.getString("species");
                int animal_id = rs.getInt("animal_id");
                String imagePath = rs.getString("imagepath");
                String description = rs.getString("description");
                Animal animal = new Dog(name, age, date, weight, isChildFriendly, breed, species, animal_id, imagePath, description);
                animals.add(animal);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return animals;
    }

    public int rsToMaxAnimalID(ResultSet rs) {
        Integer max = 0;
        try {
            rs.next();
            max = rs.getInt("max");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return max;
    }

    public int rsToMaxCageID(ResultSet rs) {
        Integer max = 0;
        try {
            rs.next();
            max = rs.getInt("max");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return max;
    }

    public HashMap<Integer, Cage> rsToCageMap(ResultSet rs, ArrayList<Animal> animals) {
        HashMap<Integer, Cage> cageHashMap = new HashMap<>();

        while (true) {
            try {
                if (!rs.next()) break;

                int cageID = rs.getInt("cageid");
                String cageSize = rs.getString("cagesize");
                String cageType = rs.getString("cagetype");
                Boolean isAvailable = rs.getBoolean("isavailable");
                Integer animalID = rs.getInt("occupied_by");
                Animal occupiedBy = null;

                if (!isAvailable) {
                    for (Animal animal : animals) {
                        if (animal.getAnimalID() == animalID) {
                            occupiedBy = animal;
                        }
                    }
                }

                cageHashMap.put(cageID, new Cage(cageID,cageSize,cageType,isAvailable, occupiedBy));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return cageHashMap;
    }

    public HashMap<Integer, FosterFamily> rsToFosterFamilyMap(ResultSet rs, ArrayList<Animal> animals) {
        HashMap<Integer, FosterFamily> fosterFamilyMap = new HashMap<>();

        while (true) {
            try {
                if (!rs.next()) break;

                int familyID = rs.getInt("family_id");
                String name = rs.getString("name");
                String address = rs.getString("address");
                boolean hasChildren = rs.getBoolean("has_children");
                boolean hasAnimal = rs.getBoolean("has_animal");
                int animalID = rs.getInt("animalid");

                Animal animalInCare = null;

                if (hasAnimal) {
                    for (Animal animal : animals) {
                        if (animal.getAnimalID() == animalID) {
                            animalInCare = animal;
                        }
                    }
                }

                fosterFamilyMap.put(familyID, new FosterFamily(familyID, name, address, hasChildren, hasAnimal, animalInCare));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return fosterFamilyMap;
    }

    public int rsToMaxFosterFamilyID(ResultSet rs) {
        Integer max = 0;
        try {
            rs.next();
            max = rs.getInt("max");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return max;
    }

    public String[] fosterFamilyToStringArray(FosterFamily fosterFamily) {
        return new String[]{String.valueOf(fosterFamily.getFamilyID()),
                fosterFamily.getName(),
                fosterFamily.getAddress(),
                String.valueOf(fosterFamily.getHasChildren()),
                String.valueOf(fosterFamily.getHasAnimal())
        };
    }

}