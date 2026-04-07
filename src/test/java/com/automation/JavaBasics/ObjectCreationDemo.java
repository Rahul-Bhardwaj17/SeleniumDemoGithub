package com.automation.JavaBasics;

/**
 * Topic: Creating Objects in Java
 * -------------------------------
 * An Object is an instance of a Class.
 * A Class is a blueprint, and an Object is a real-world entity created from
 * that blueprint.
 * 
 * Syntax:
 * ClassName objectName = new ClassName();
 * 
 * 1. Declaration: "ClassName objectName" - variable name associated with object
 * type.
 * 2. Instantiation: "new" keyword creates the object.
 * 3. Initialization: "ClassName()" constructor initializes the new object.
 */
public class ObjectCreationDemo {

    // Instance Variables (Attributes of the object)
    String brand;
    String model;
    int year;

    // Constructor (Special method to initialize objects)
    public ObjectCreationDemo(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Instance Method (Behavior of the object)
    public void startEngine() {
        System.out.println("Starting the engine of " + brand + " " + model);
    }

    public static void main(String[] args) {

        System.out.println("--- Creating Object 1 ---");
        // Creating an object of 'ObjectCreationDemo' class
        // Syntax: ClassName objName = new Constructor(params);
        ObjectCreationDemo car1 = new ObjectCreationDemo("Toyota", "Camry", 2022);

        // Accessing methods and variables using the object
        car1.startEngine();
        System.out.println("Car 1 Year: " + car1.year);

        System.out.println("\n--- Creating Object 2 ---");
        // Creating another distinct object from the same class blueprint
        ObjectCreationDemo car2 = new ObjectCreationDemo("Tesla", "Model 3", 2023);

        car2.startEngine();
        System.out.println("Car 2 Year: " + car2.year);
    }
}
