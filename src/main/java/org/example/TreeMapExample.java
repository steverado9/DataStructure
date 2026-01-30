package org.example;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        Map<String, String> capitalCities = new TreeMap<>();

        //add elements using key value pairs
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);

        //access a value using its key
        System.out.println( "capitalCities.get(England): " + capitalCities.get("England"));

        //removing key/value pair using the key
        capitalCities.remove("England");
        System.out.println(capitalCities);

        //looping through a TreeMap with foreach
        for (String i : capitalCities.keySet()) {
            System.out.println("keys: " + i + " values: " + capitalCities.get(i));
        }
    }
}
