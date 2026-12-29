/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ahmed
 */
public class main {
    public static void main(String[] args) {
        Project project = new Project();

        project.readShapes();

        System.out.println("\n--- Area and Perimeter ---");
        project.calculateAll();

        System.out.println("\n--- All Info ---");
        project.displayAll();
    }
}