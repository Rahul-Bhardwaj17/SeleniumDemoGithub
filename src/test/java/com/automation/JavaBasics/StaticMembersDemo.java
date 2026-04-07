package com.automation.JavaBasics;

/**
 * Topic: Static vs Non-Static Members
 * -----------------------------------
 * The 'static' keyword means a member (variable or method) belongs to the CLASS
 * itself,
 * not to any specific INSTANCE (object) of the class.
 * 
 * 1. Static Variables:
 * - Shared among all instances of the class.
 * - Memory is allocated only once when the class is loaded.
 * - Accessed using ClassName.variableName (recommended).
 * 
 * 2. Static Methods:
 * - Can be called without creating an object.
 * - Can ONLY access other static members directly.
 * - Cannot verify 'this' or 'super' keywords.
 * 
 * 3. Why is main() static?
 * - The JVM calls main() before any objects are created.
 * - Making it static allows JVM to invoke it without instantiating the class.
 */
public class StaticMembersDemo {

    // Instance Variable (One copy per object)
    int instanceCount = 0;

    // Static Variable (Only ONE copy for the entire class)
    static int staticCount = 0;

    // Constructor: Called every time an object is created
    public StaticMembersDemo() {
        instanceCount++;
        staticCount++;
        System.out.println("New object created!");
    }

    public void displayCounts() {
        System.out.println("Instance Count (Unique to this object): " + instanceCount);
        System.out.println("Static Count (Shared by all objects): " + staticCount);
    }

    // Static Method
    public static void staticMethod() {
        System.out.println("Inside Static Method");
        // System.out.println(instanceCount); // ERROR: Cannot access non-static member
        System.out.println("Accessing static variable directly: " + staticCount);
    }

    public static void main(String[] args) {

        System.out.println("--- Static Access ---");
        // Accessing static members directly via Class Name (or just name if in same
        // class)
        StaticMembersDemo.staticMethod();
        System.out.println("Initial Static Count: " + StaticMembersDemo.staticCount);

        System.out.println("\n--- Object 1 ---");
        StaticMembersDemo obj1 = new StaticMembersDemo();
        obj1.displayCounts();
        // Expected: Instance=1, Static=1

        System.out.println("\n--- Object 2 ---");
        StaticMembersDemo obj2 = new StaticMembersDemo();
        obj2.displayCounts();
        // Expected: Instance=1, Static=2 (Shared value incremented)

        System.out.println("\n--- Object 3 ---");
        StaticMembersDemo obj3 = new StaticMembersDemo();
        obj3.displayCounts();
        // Expected: Instance=1, Static=3
    }
}
