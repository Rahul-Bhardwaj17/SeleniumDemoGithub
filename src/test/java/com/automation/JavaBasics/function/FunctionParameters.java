package com.automation.JavaBasics.function;

/**
 * Topic: Function Input Parameters
 * --------------------------------
 * Information can be passed to functions as parameter.
 * Parameters act as variables inside the function.
 */
public class FunctionParameters {

    public static void main(String[] args) {

        // Passing a single parameter
        greet("John");
        greet("Jane");

        // Passing multiple parameters
        introduce("Alice", 25);
        introduce("Bob", 30);
    }

    // Function with one String parameter
    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // Function with two parameters (String and int)
    public static void introduce(String name, int age) {
        System.out.println("My name is " + name + " and I am " + age + " years old.");
    }
}
