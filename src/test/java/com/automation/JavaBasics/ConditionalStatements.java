package com.automation.JavaBasics;

/**
 * Topic: Conditional Statements
 * -----------------------------
 * Allows the program to make decisions based on conditions.
 */
public class ConditionalStatements {

    public static void main(String[] args) {

        int number = 10;

        // 1. If Statement
        // Executes block if condition is true
        if (number > 0) {
            System.out.println("The number is positive.");
        }

        // 2. If-Else Statement
        // Executes one block if true, another if false
        if (number % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        // 3. If-Else-If Ladder
        // Checks multiple conditions
        int score = 75;
        if (score >= 90) {
            System.out.println("Grade A");
        } else if (score >= 80) {
            System.out.println("Grade B");
        } else if (score >= 70) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade F");
        }

        // 4. Switch Statement
        // Selects one of many code blocks to be executed
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Other Day");
        }
    }
}
