package org.example;

import java.util.HashSet;
import java.util.Set;

public class HashsetExamples {
    public static void main(String[] args) {

        Set<String> cars = new HashSet<String>();

        //add elements into the hashset
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        cars.add("BMW"); //skipped duplicate
        System.out.println(cars);

        //check if an element exist
        System.out.println("cars.contains(Mazda): " + cars.contains("Mazda"));

        //remove element in the Hashset
        System.out.println("cars.remove(Volvo): " + cars.remove("Volvo"));

        //count the size of the hashset
        System.out.println( "cars.size() " + cars.size());

        //looping using a forEach loop
        for (String car : cars) {
            System.out.println(car);
        }
    }
}
