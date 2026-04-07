package com.automation.JavaBasics;

/**
 * Topic: Operators
 * ----------------
 * Symbols used to perform operations on variables and values.
 */
public class OperatorsDemo {

    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        // --- 1. Arithmetic Operators ---
        System.out.println("--- Arithmetic ---");
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        System.out.println("Division (a / b): " + (a / b)); // Integer division (result is 3)
        System.out.println("Modulus (Remainder) (a % b): " + (a % b)); // Result is 1 (10 / 3 = 3 remainder 1)

        // --- 2. Relational (Comparison) Operators ---
        // Return true or false
        System.out.println("\n--- Relational ---");
        System.out.println("Is a > b? " + (a > b));
        System.out.println("Is a == b? " + (a == b));
        System.out.println("Is a != b? " + (a != b));

        // --- 3. Logical Operators ---
        // Used to combine multiple boolean expressions
        // && (AND): Both must be true
        // || (OR): At least one must be true
        // ! (NOT): Reverses the boolean value
        System.out.println("\n--- Logical ---");
        boolean x = true;
        boolean y = false;

        System.out.println("True AND False (x && y): " + (x && y));
        System.out.println("True OR False (x || y): " + (x || y));
        System.out.println("NOT True (!x): " + (!x));

        // --- 4. Assignment Operators ---
        System.out.println("\n--- Assignment ---");
        int c = 10;
        c += 5; // Same as: c = c + 5;
        System.out.println("c += 5: " + c);

        // Increment/Decrement
        c++; // Increment by 1
        System.out.println("c++: " + c);
    }
}
