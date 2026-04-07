package com.automation.JavaBasics.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

/**
 * Topic: File Input/Output (I/O)
 * ------------------------------
 * Demonstrates how to write to and read from a text file in Java.
 */
public class FileIODemo {

    public static void main(String[] args) {
        // Get the current working directory, regardless of whose computer this is
        // running on!
        String projectPath = System.getProperty("user.dir");
        System.out.println("Project Path: " + projectPath);
        String relativePath = "selenium-framework/src/test/java/com/automation/fileio/demo_test_file.txt";

        // This combines the path dynamically so it's guaranteed to work safely
        // everywhere.
        // It's using File.separator depending on Windows vs Linux/Mac (\\ vs /).
        String fileName = projectPath + File.separator + relativePath;

        System.out.println("--- Starting File I/O Demonstration ---");

        // 1. Write to a File
        writeToFile(fileName);

        // 2. Read from a File
        readFromFile(fileName);

        // 3. (Optional) Clean up - delete the file after demonstration
        // deleteFile(fileName);

        System.out.println("--- File I/O Demonstration Completed ---");
    }

    /**
     * Writes sample text to a file using FileWriter and BufferedWriter.
     */
    public static void writeToFile(String fileName) {
        System.out.println("\n[Writing to File] -> " + fileName);

        // 1. First, create a File object
        File targetFile = new File(fileName);

        // 2. We can check and create the parent directory if it doesn't exist
        File parentDir = targetFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            boolean dirCreated = parentDir.mkdirs(); // Creates the directory and any necessary necessary parents
            if (dirCreated) {
                System.out.println("Created necessary directory path: " + parentDir.getPath());
            }
        }

        // 3. Now, we use try-with-resources to automatically close the writers
        // Notice we can pass the 'File' object directly to FileWriter
        try (FileWriter fileWriter = new FileWriter(targetFile);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

            bufferedWriter.write("Hello, World!");
            bufferedWriter.newLine(); // Move to the next line
            bufferedWriter.write("This is a demonstration of File I/O in Java.");
            bufferedWriter.newLine();
            bufferedWriter.write("End of file.");

            System.out.println("Successfully wrote data to the file.");

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    /**
     * Reads text from a file using FileReader and BufferedReader.
     */
    public static void readFromFile(String fileName) {
        System.out.println("\n[Reading from File] -> " + fileName);
        System.out.println("---------------------------------------");

        // Use try-with-resources to automatically close the readers
        try (FileReader fileReader = new FileReader(fileName);
                BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            String line;
            // Read line by line until the end of the file (null)
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("---------------------------------------");
            System.out.println("Finished reading the file.");

        } catch (IOException e) {
            System.err.println("An error occurred while reading from the file.");
            e.printStackTrace();
        }
    }

    /**
     * Deletes the specified file.
     */
    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("\n[Cleanup] Deleted the file: " + fileName);
            } else {
                System.out.println("\n[Cleanup] Failed to delete the file.");
            }
        }
    }
}
