package org.example;

import java.util.ArrayList;

//Using raw types like ArrayList without specifying a type
//(e.g. ArrayList<String>) usually causes an "unchecked" warning.
public class SuppressWarningsExample {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        ArrayList cars = new ArrayList();
        cars.add("Volvo");
        System.out.println(cars);
    }
}
