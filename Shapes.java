/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
public class Shapes {

    protected String name;

    public Shapes(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void area() {
        System.out.println("Area: not defined for a general shape");
    }

    public void perimeter() {
        System.out.println("Perimeter: not defined for a general shape");
    }

    public void displayInfo() {
        System.out.println("Shape name: " + name);
    }
}
