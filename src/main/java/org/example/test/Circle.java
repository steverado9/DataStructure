package org.example.test;

public class Circle implements Shape{
    private double radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return (double) (22 /7) * this.radius * this.radius;
    }
}
