package org.example;

public class GenerictypeExample<T> {
    T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }

    public static void main(String[] args) {
        //create a Box to hold a String
        GenerictypeExample<String> stringBox = new GenerictypeExample<>();
        stringBox.set("Hello");
        System.out.println("value: " + stringBox.get());

        //create a box to hold an Integer
        GenerictypeExample<Integer> intBox = new GenerictypeExample<>();
        intBox.set(50);
        System.out.println("Value: " + intBox.get());

    }
}
