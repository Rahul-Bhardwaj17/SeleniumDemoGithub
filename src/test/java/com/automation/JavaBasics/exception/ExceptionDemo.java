package com.automation.JavaBasics.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Topic: Exceptions in Java
 * -------------------------
 * Demonstrates the difference between Checked and Unchecked Exceptions.
 */
public class ExceptionDemo {

    public static void main(String[] args) {
        System.out.println("--- Exception Handling Demonstration ---");

        // 1. Unchecked Exception Example
        System.out.println("\n[1] Unchecked Exception Demo:");
        demonstrateUncheckedException();

        // 2. Checked Exception Example
        System.out.println("\n[2] Checked Exception Demo:");
        demonstrateCheckedException();

        System.out.println("\n--- Program Execution Successfully Completed ---");
    }

    /**
     * Unchecked Exception (Runtime Exception)
     * These are exceptions that are not checked at compile-time.
     * Examples: ArithmeticException, NullPointerException,
     * ArrayIndexOutOfBoundsException.
     * You are NOT forced by the compiler to handle them using try-catch blocks,
     * but it's good practice to prevent the program from crashing.
     */
    public static void demonstrateUncheckedException() {
        try {
            int a = 10;
            int b = 0;
            // This will cause an ArithmeticException (divide by zero)
            System.out.println("Attempting to divide " + a + " by " + b + "...");
            int result = a / b;
            System.out.println("Result: " + result); // This line will not execute

        } catch (ArithmeticException e) {
            System.out.println("Caught an Unchecked Exception!");
            System.out.println("Error Message: " + e.getMessage());
        }
    }

    /**
     * Checked Exception
     * These are exceptions that are checked at compile-time.
     * The compiler FORCES you to either handle them using a try-catch block
     * or declare them using the 'throws' keyword in the method signature.
     * Examples: IOException, FileNotFoundException, SQLException.
     */
    public static void demonstrateCheckedException() {
        // Attempting to read a file that does not exist
        File file = new File("non_existent_file.txt");

        // If we don't put this in a try-catch block, the code will NOT compile.
        try {
            System.out.println("Attempting to read file: " + file.getName() + "...");
            try (FileReader reader = new FileReader(file)) {
                System.out.println("File opened successfully.");
            }

        } catch (java.io.IOException e) {
            System.out.println("Caught a Checked Exception!");
            System.out.println("Error Message: " + e.getMessage());
        }
    }
}
