/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
public class Rectangle extends Shapes {

    private double length;
    private double width;

    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public void area() {
        System.out.println("Area = " + length * width);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter = " + 2 * (length + width));
    }

    @Override
    public void displayInfo() {
        System.out.println("Rectangle name: " + name + ", Length: " + length + ", Width: " + width);
        area();
        perimeter();
    }
}