package com.automation.JavaBasics;

/**
 * Topic: Concept of Class File
 * ----------------------------
 * A class is the core building block of Java.
 * It is a template that defines the structure and behavior of objects.
 *
 * Anatomy of a Class:
 * 1. Package Declaration: Defines the folder structure (e.g., package
 * com.automation;).
 * 2. Class Declaration: The name of the class (must match the filename).
 * 3. Class Body: Enclosed in curly braces {}, contains variables and methods.
 */
public class ConceptOfClass {

    // Class Variables (Fields) - State of the object
    String className = "ConceptOfClass";
    int year = 2024;

    // Methods - Behavior of the object
    public void displayInfo() {
        System.out.println("This is class: " + className);
        System.out.println("Created in year: " + year);
    }

    public static void main(String[] args) {
        // Creating an Object of the Class
        // ClassName objectName = new ClassName();
        ConceptOfClass myObject = new ConceptOfClass();

        // Using the object to access methods
        myObject.displayInfo();
    }
}
