/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
public class Square extends Shapes {

    private double side_length;

    public Square(String name, double side_length) {
        super(name);
        this.side_length = side_length;
    }

    public void setSideLength(double side_length) {
        this.side_length = side_length;
    }

    public double getSideLength() {
        return side_length;
    }

    @Override
    public void area() {
        System.out.println("Area = " + side_length * side_length);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter = " + 4 * side_length);
    }

    @Override
    public void displayInfo() {
        System.out.println("Square name: " + name + ", Side length: " + side_length);
        area();
        perimeter();
    }
}