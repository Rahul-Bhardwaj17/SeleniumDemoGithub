package com.automation.JavaBasics;

/**
 * Topic: Access Modifiers
 * -----------------------
 * Control the visibility and accessibility of classes, methods, and variables.
 *
 * 1. Private:
 * - Accessible ONLY within the SAME class.
 * - Most restrictive.
 * - Use getter/setter methods to access private data (Encapsulation).
 *
 * 2. Default (No Keyword):
 * - Accessible within the SAME package.
 * - If you don't specify a modifier, it's default.
 *
 * 3. Protected:
 * - Accessible within the SAME package.
 * - Accessible in SUBCLASSES (even if they are in a different package).
 *
 * 4. Public:
 * - Accessible from ANYWHERE (any class, any package).
 * - Least restrictive.
 */
class DataEntry {
    // Private variable: Only accessible inside DataEntry class
    private String password = "SecretPassword123";

    // Default variable: Accessible in same package (com.automation)
    String username = "admin";

    // Protected variable: Accessible in same package + subclasses
    protected int items = 10;

    // Public variable: Accessible everywhere
    public String appName = "DemoApp";

    // Getter method to access private data
    public String getPassword() {
        return password;
    }
}

public class AccessModifiersDemo {

    public static void main(String[] args) {
        DataEntry data = new DataEntry();

        // 1. Accessing Public Member (Allowed)
        System.out.println("Public: " + data.appName);

        // 2. Accessing Default Member (Allowed - same package)
        System.out.println("Default: " + data.username);

        // 3. Accessing Protected Member (Allowed - same package)
        System.out.println("Protected: " + data.items);

        // 4. Accessing Private Member (NOT Allowed directly)
        // System.out.println(data.password); // ERROR: The field DataEntry.password is
        // not visible

        // Correct way to access private: via public getter method
        System.out.println("Private (via Getter): " + data.getPassword());
    }
}
