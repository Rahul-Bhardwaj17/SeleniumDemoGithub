package com.automation.JavaBasics.fileio.loop;

import com.automation.JavaBasics.function.FunctionsBasics;

/**
 * Topic: Loops
 * ------------
 * Loops are used to execute a block of code repeatedly.
 */
public class Loops {

    public static void main(String[] args) {
        // Use the example function from FunctionsBasics to avoid unused variable warnings
        com.automation.JavaBasics.function.FunctionsBasics.printMessage();

        // 1. For Loop
        // Use when you know exactly how many times you want to loop.
        System.out.println("--- For Loop ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // 2. While Loop
        // Use when you want to loop as long as a condition is true.
        System.out.println("\n--- While Loop ---");
        int j = 1;
        while (j <= 5) {
            System.out.println("While Count: " + j);
            j++; // Important: increment to avoid infinite loop
        }

        // 3. Do-While Loop
        // Executes the block ONCE, then checks the condition.
        System.out.println("\n--- Do-While Loop ---");
        int k = 1;
        do {
            System.out.println("Do-While Count: " + k);
            k++;
        } while (k <= 5);

        // 4. Enhanced For Loop (For-Each)
        // Used exclusively to loop through elements in an array.
        System.out.println("\n--- For-Each Loop ---");
        String[] cars = { "Volvo", "BMW", "Ford", "Mazda" };
        for (String car : cars) {
            System.out.println(car);
        }

        // 5. Continue Statement
        // Skips the current iteration and jumps to the next one.
        System.out.println("\n--- Continue Statement ---");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skipping 3...");
                continue; // Skips printing 3
            }
            System.out.println("Value: " + i);
        }
    }
}
