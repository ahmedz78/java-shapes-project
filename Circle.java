/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
public class Circle extends Shapes {

    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public void area() {
        System.out.println("Area: " + Math.PI * radius * radius);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter: " + 2 * Math.PI * radius);
    }

    @Override
    public void displayInfo() {
        System.out.println("Circle name: " + name + ", radius: " + radius);
        area();
        perimeter();
    }
}
