package com.automation.JavaBasics;

/**
 * Topic: Variable Scope (Local vs Global)
 * ---------------------------------------
 * Scope refers to the accessibility of a variable.
 * 
 * 1. Instance Variables (Global to the class):
 * - Declared inside the class but outside any method.
 * - Accessible by all methods in the class (if not static, need object to
 * access).
 * - Have default values (int=0, boolean=false, object=null).
 * 
 * 2. Local Variables:
 * - Declared inside a method or block.
 * - Accessible ONLY within that method/block.
 * - MUST be initialized before use (no default values).
 */
public class VariableScopeDemo {

    // Instance Variable (Global Scope)
    // Can be accessed by any method in this class (using an object if non-static)
    int globalVar = 100;

    public void methodOne() {
        // Local Variable
        // Only visible inside methodOne()
        int localVar = 10;

        System.out.println("--- Inside methodOne ---");
        System.out.println("Local Variable: " + localVar);
        System.out.println("Global Variable: " + globalVar); // accessing instance variable
    }

    public void methodTwo() {
        System.out.println("\n--- Inside methodTwo ---");
        // System.out.println(localVar); // ERROR: localVar cannot be resolved here

        System.out.println("Global Variable is accessible here too: " + globalVar);

        // Modifying global variable
        globalVar = 200;
        System.out.println("Global Variable after modification: " + globalVar);
    }

    public static void main(String[] args) {
        // Creating object to access instance members
        VariableScopeDemo obj = new VariableScopeDemo();

        obj.methodOne();
        obj.methodTwo();

        // Re-checking value to see if modification persisted
        System.out.println("\n--- Inside Main ---");
        System.out.println("Value of Global Var after methodTwo modified it: " + obj.globalVar);
    }
}
