package com.automation.JavaBasics;

public class ArraysDemo {

    public static void main(String[] args) {

        int[] numbers = new int[5]; // Creates array of size 5 (indices 0-4)
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        String[] fruits = { "Apple", "Banana", "Cherry", "Date" };

        System.out.println("First Fruit: " + fruits[0]);
        System.out.println("Third number: " + numbers[2]);

        System.out.println("Number of fruits: " + fruits.length);

        System.out.println("\n--- Using For Loop ---");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Fruit at index " + i + ": " + fruits[i]);
        }

        System.out.println("\n--- Using For-Each Loop ---");
        for (String f : fruits) {
            System.out.println(f);
        }
    }
}
