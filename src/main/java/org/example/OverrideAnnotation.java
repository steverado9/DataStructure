package org.example;

public class OverrideAnnotation {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends OverrideAnnotation {
    @Override
    void makeSound() {
        System.out.println("Wood!");
    }
}
