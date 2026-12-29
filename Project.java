/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
import java.util.ArrayList;
import java.util.Scanner;
public class Project {
    private final ArrayList<Shapes> shapes = new ArrayList<>();

    public void addShape(Shapes s) {
        shapes.add(s);
    }

    public void displayAll() {
        for (int i = 0; i < shapes.size(); i++) {
            shapes.get(i).displayInfo();
        } 
    }
    public void calculateAll() {
    for (int i = 0; i < shapes.size(); i++) {
        System.out.println("Shape: " + shapes.get(i).getName());
        shapes.get(i).area();
        shapes.get(i).perimeter();
    }
    }
    public void readShapes() {
    Scanner input = new Scanner(System.in);

    System.out.print("How many shapes? ");
    int n = input.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.print("Type (1=Circle, 2=Square, 3=Rectangle): ");
        int type = input.nextInt();

        System.out.print("Name: ");
        String name = input.next();

        switch (type) {
            case 1:
                System.out.print("Radius: ");
                double r = input.nextDouble();
                addShape(new Circle(name, r));
                break;
            case 2:
                System.out.print("Side length: ");
                double s = input.nextDouble();
                addShape(new Square(name, s));
                break;
            case 3:
                System.out.print("Length: ");
                double l = input.nextDouble();
                System.out.print("Width: ");
                double w = input.nextDouble();
                addShape(new Rectangle(name, l, w));
                break;
            default:
                System.out.println("Invalid shape. Please enter a valid number.");
}
        }
    }
}
    


