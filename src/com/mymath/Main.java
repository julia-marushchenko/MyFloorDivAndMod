// Java program to use method floorDiv() and floorMod()
package com.mymath;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Printing result after division without decimal part
        System.out.println(Math.floorDiv(10, 11)); // Output: 0
        System.out.println(Math.floorDiv(10, 5)); // Output: 2
        System.out.println(Math.floorDiv(10, 2)); // Output: 5
        System.out.println(Math.floorDiv(9, 3)); // Output: 3
        System.out.println(Math.floorDiv(7, 2)); // Output: 3
        // Printing rest of division
        System.out.println(Math.floorMod(9, 2)); // Output: 1
        System.out.println(Math.floorMod(8L, 2L)); // Output: 0
    }
}