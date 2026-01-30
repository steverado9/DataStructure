package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {

        List<String> cars = new ArrayList<>(); //created an ArrayList object
        //add elements
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        //add element using the index
        cars.add(0, "volvo");
        System.out.println("cars: " + cars);

        //accessing an element using the index
        System.out.println("cars.get(0) = " + cars.getFirst());

        //changing an element
        System.out.println("cars.set(0, Opel " + cars.set(0, "Opel"));

        //Remove an element
        System.out.println("cars.remove(0) " + cars.remove(0));

        //arraylist size
        System.out.println("size: " + cars.size());

        //sort cars alphabetically
        Collections.sort(cars);

        //looping through the arraylist with a for loop
        System.out.println("Loop through an arraylist with the for loop and print the elements");
        for (int i = 0; i < cars.size(); i++) {
            System.out.println(cars.get(i));
        }

        //looping using a foreach loop
        System.out.println(" ");
        System.out.println("Loop through an arraylist with the forEach loop and print the elements");
        for (String car : cars) {
            System.out.println(car);
        }

    }
}
