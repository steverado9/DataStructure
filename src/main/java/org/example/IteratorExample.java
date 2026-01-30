package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {
    public static void main(String[] args) {

        //Make a collection
        List<String> cars = new ArrayList<>();
        cars.add("Volvo");
        cars.add("Volvo");
        cars.add("Volvo");
        cars.add("Volvo");

        //Get the iterator
        Iterator<String> it = cars.iterator();

        System.out.println(it.next());
    }
}
