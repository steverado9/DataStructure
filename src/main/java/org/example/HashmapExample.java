package org.example;

import java.util.HashMap;
import java.util.Map;

public class HashmapExample {
    public static void main(String[] args) {

        Map<String, String> capitalCities = new HashMap<>();

        //adding elements using the key and value
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);

        //access the value in a HashMap using it key to get the value
        System.out.println("capitalCities.get(England) " + capitalCities.get("England"));

        //remove an item, using it key
        capitalCities.remove("England");
        System.out.println(capitalCities);

        System.out.println("capitalCities.size(): " + capitalCities.size());

        System.out.println("Print the keys of the HashMap");
        for (String i : capitalCities.keySet()) {
            System.out.println(i);
        }

        System.out.println("Print the values of the Hashmap");
        for (String i : capitalCities.values()) {
            System.out.println(i);
        }

        System.out.println("Print key and values");
        for (String i : capitalCities.keySet()) {
            System.out.println("keys: " + i + " values: " + capitalCities.get(i));
        }
    }
}
