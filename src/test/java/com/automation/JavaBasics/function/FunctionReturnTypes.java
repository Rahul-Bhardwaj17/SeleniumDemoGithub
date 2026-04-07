package com.automation.JavaBasics.function;

/**
 * Topic: Function Return Types
 * ----------------------------
 * A method can return a value using the 'return' keyword.
 * The 'void' keyword means the method does not return a value.
 */
public class FunctionReturnTypes {

    public static void main(String[] args) {

        // 1. Receiving an integer result
        int sum = add(5, 10);
        System.out.println("Sum is: " + sum);

        // 2. Receiving a boolean result
        boolean check = isEven(4);
        System.out.println("Is 4 even? " + check);

        // 3. Receiving a String result
        String msg = getWelcomeMessage();
        System.out.println(msg);
    }

    // Returns an integer (int)
    public static int add(int x, int y) {
        return x + y;
    }

    // Returns a boolean (true/false)
    public static boolean isEven(int number) {
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // Returns a String
    public static String getWelcomeMessage() {
        return "Welcome to Java Learning!";
    }
}
