package com.automation.JavaBasics;

/**
 * Topic: Polymorphism (Overloading vs Overriding)
 * -----------------------------------------------
 * Polymorphism means "many forms".
 *
 * 1. Method Overloading (Compile-Time Polymorphism):
 * - Same method NAME, different PARAMETERS (count, type, or order).
 * - Happens in the SAME class.
 * - Return type doesn't matter for overloading.
 *
 * 2. Method Overriding (Run-Time Polymorphism):
 * - Same method NAME, same PARAMETERS.
 * - Happens in Parent (Super) and Child (Sub) classes.
 * - Child class provides a specific implementation of a method already defined
 * in Parent class.
 * - Use @Override annotation.
 */

// Parent Class for Overriding Example
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a generic sound");
    }
}

// Child Class for Overriding Example
class Dog extends Animal {
    // Overriding the makeSound method
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}

public class PolymorphismDemo {

    // --- Method Overloading Examples ---
    public void add(int a, int b) {
        System.out.println("Sum of 2 integers: " + (a + b));
    }

    public void add(int a, int b, int c) {
        System.out.println("Sum of 3 integers: " + (a + b + c));
    }

    public void add(double a, double b) {
        System.out.println("Sum of 2 doubles: " + (a + b));
    }

    public static void main(String[] args) {
        PolymorphismDemo demo = new PolymorphismDemo();

        System.out.println("--- Method Overloading (Compile-Time) ---");
        // Compiler decides which method to call based on arguments
        demo.add(10, 20); // Calls 2-int version
        demo.add(10, 20, 30); // Calls 3-int version
        demo.add(5.5, 2.2); // Calls double version

        System.out.println("\n--- Method Overriding (Run-Time) ---");
        Animal genericAnimal = new Animal();
        genericAnimal.makeSound(); // Calls Animal's method

        Animal myDog = new Dog(); // Upcasting (Parent ref = Child obj)
        // At runtime, JVM sees the object is a Dog, so it calls Dog's method
        myDog.makeSound();
    }
}
