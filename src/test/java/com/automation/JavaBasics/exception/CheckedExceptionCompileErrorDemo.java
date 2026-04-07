package com.automation.JavaBasics.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Topic: Checked Exceptions (Compile-Time Errors)
 * -----------------------------------------------
 * This class demonstrates handling of checked exceptions using
 * try-with-resources and proper exception handling so it compiles cleanly.
 */
public class CheckedExceptionCompileErrorDemo {

    public static void main(String[] args) {

        System.out.println("Demonstrating Checked Exception Compile Errors (fixed)...");

        File file = new File("test.txt");
        // Use try-with-resources so FileReader is closed automatically
        try (FileReader reader = new FileReader(file)) {
            System.out.println("Opened file: " + file.getName());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }

        // Sleep handled with try-catch
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
