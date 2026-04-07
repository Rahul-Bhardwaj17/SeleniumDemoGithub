package com.automation.JavaBasics;

/**
 * Topic: String Class and Functions
 * ---------------------------------
 * String in Java is an Object, not a primitive type. It represents a sequence
 * of characters.
 *
 * Important Concepts:
 * 1. String Immutability: Once a String object is created, it cannot be
 * changed.
 * Any modification creates a new String object.
 * 2. String Pool: Java manages memory efficiently by storing unique Strings in
 * a special pool.
 */
public class StringManipulation {

    public static void main(String[] args) {

        String str = "  Hello, Java World!  ";
        String str2 = "hello, java world!";

        // --- Common Methods ---

        // 1. Length of the string
        System.out.println("Original String: '" + str + "'");
        System.out.println("Length: " + str.length());

        // 2. Trimming whitespace (start and end)
        String trimmedStr = str.trim();
        System.out.println("Trimmed String: '" + trimmedStr + "'");

        // 3. Changing Case
        System.out.println("Uppercase: " + trimmedStr.toUpperCase());
        System.out.println("Lowercase: " + trimmedStr.toLowerCase());

        // 4. Checking Equality
        // NEVER compare strings with '==' (compares references)
        // ALWAYS use .equals() (compares content)
        System.out.println("Equals (Case Sensitive): " + trimmedStr.equals(str2));
        System.out.println("Equals (Ignore Case): " + trimmedStr.equalsIgnoreCase(str2));

        // 5. Contains
        System.out.println("Contains 'Java': " + trimmedStr.contains("Java"));

        // 6. Substring (Extracting part of a string)
        // "Hello, Java World!"
        // 0123456789...
        System.out.println("Substring (from index 7): " + trimmedStr.substring(7));
        System.out.println("Substring (7 to 11): " + trimmedStr.substring(7, 11)); // Expect "Java"

        // 7. Replacing Characters
        System.out.println("Replace 'World' with 'Students': " + trimmedStr.replace("World", "Students"));

        // 8. Splitting Strings
        String fruits = "Apple,Banana,Orange";
        String[] fruitArray = fruits.split(",");

        System.out.println("\n--- Split String ---");
        for (String fruit : fruitArray) {
            System.out.println(fruit);
        }
    }
}
