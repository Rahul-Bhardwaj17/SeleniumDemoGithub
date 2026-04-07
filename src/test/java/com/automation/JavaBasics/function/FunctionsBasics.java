package com.automation.JavaBasics.function;

/**
 * Topic: What are Functions?
 * --------------------------
 * A function (or method) is a block of code that performs a specific task.
 * It runs only when it is called.
 *
 * Syntax:
 * access_modifier return_type method_name() {
 * // body
 * }
 */
public class FunctionsBasics {

    public static void main(String[] args) {
        System.out.println("Program Started");

        // Calling the function
        printMessage();
        printMessage(); // Can be called multiple times

        System.out.println("Program Ended");
    }

    // A simple function (method)
    // public: accessible from anywhere
    // static: belongs to the class (can call without creating object)
    // void: returns nothing
    public static void printMessage() {
        System.out.println("Hello! This is a function.");
    }
}
