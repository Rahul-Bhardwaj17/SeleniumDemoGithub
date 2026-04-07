package com.automation.JavaBasics;

/**
 * Topic: First Java Program & Concept of Class File
 * -----------------------------------------------
 * 1. Class: A class is a blueprint or template for creating objects.
 * - Every Java program must have at least one class.
 * - The filename must match the public class name (e.g.,
 * FirstJavaProgram.java).
 *
 * 2. Main Method: The entry point of any Java application.
 * - public: Accessible from everywhere.
 * - static: Belongs to the class, not an object.
 * - void: Does not return any value.
 * - main: The name of the method.
 * - String[] args: Command-line arguments.
 *
 * 3. System.out.println: Used to print text to the console.
 */
public class FirstJavaProgram {

    // This is the main method - the starting point of execution
    public static void main(String[] args) {

        // Printing a string to the console
        System.out.println("Hello, Welcome to Java Automation!");

        // Printing a number
        System.out.println(2024);

        // Printing a calculation
        System.out.println("2 + 2 = " + (2 + 2));
    }
}
