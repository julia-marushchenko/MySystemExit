/**
 *  Java program to use method exit().
 */

package com.mysystem;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an array.
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        // Iterating through the array.
        for(int i = 0; i < arr.length; i++) {

            // Condition.
            if(arr[i] > 5) {

                // Printing notification.
                System.out.println("Exit");

                // Terminating JVM.
                System.exit(0);

            } else {

                // Printing values of the array.
                System.out.println("arr[" + i + "] = " + arr[i]);

            }
        }
    }
}