package com.automation.JavaBasics;

/**
 * Topic: Datatypes in Java
 * ------------------------
 * Java is a strongly typed language, meaning every variable must have a
 * declared type.
 *
 * Primitive Data Types (STORE VALUES DIRECTLY):
 * 1. byte: 8-bit integer (-128 to 127)
 * 2. short: 16-bit integer
 * 3. int: 32-bit integer (Most common for whole numbers)
 * 4. long: 64-bit integer (Use 'L' suffix, e.g., 100000L)
 * 5. float: 32-bit floating point (Use 'f' suffix, e.g., 10.5f)
 * 6. double: 64-bit floating point (Most common for decimals)
 * 7. char: Single 16-bit Unicode character (Use single quotes, e.g., 'A')
 * 8. boolean: true or false
 *
 * Non-Primitive Data Types (STORE REFERENCES):
 * - String, Arrays, Classes, Interfaces
 */
public class VariablesAndDataTypes {
    int age1 = 50;

    public static void main(String[] args) {

        // --- Integer Types ---
        int age = 25;
        long population = 7000000000L; // Note the 'L'

        // --- Floating Point Types ---
        double price = 19.99;
        float tax = 2.5f; // Note the 'f'

        // --- Character Type ---
        char grade = 'A';
        char symbol = '$';

        // --- Boolean Type ---
        boolean isJavaFun = true;
        boolean isFishTasty = false;

        // --- String (Class) ---
        String greeting = "Hello Students!";

        // Printing values
        System.out.println("Age of some guy: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java Fun? " + isJavaFun);
        System.out.println("Message: " + greeting);
        // Use otherwise-unused variables so static analysis doesn't flag them
        System.out.println("Population: " + population);
        System.out.println("Tax: " + tax);
        System.out.println("Symbol: " + symbol);
        System.out.println("Is Fish Tasty? " + isFishTasty);

    }

    VariablesAndDataTypes obj = new VariablesAndDataTypes();
    int age = obj.age1;

}
