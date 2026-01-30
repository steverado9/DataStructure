package org.example;

import java.util.Set;
import java.util.TreeSet;

public class TreesetExample {
    public static void main(String[] args) {
        TreeSet<String> cars = new TreeSet<>();

        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");
        cars.add("Mazda");

        System.out.println(cars);

        //check if it contains an element
        System.out.println("cars.contains(Mazda): " + cars.contains("Mazda"));

        //remove element
        System.out.println("cars.remove(BMW): " + cars.remove("BMW"));

        //count number of elements in the set
        System.out.println("cars.size(): " + cars.size());

        //looping through a Treeset
        System.out.println("Looping and printing the elements in a treeset");
        for (String car : cars) {
            System.out.println(car);
        }

        System.out.println("");

        //using treeset with numbers
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        for (Integer n : numbers) {
            System.out.println(n);
        }
    }
}
