package assignment_1;

import java.util.Arrays;

public class Question1 {

    public static void main(String[] args) {

        // Question 1: Clone an array

        int[] originalArray = {10, 20, 30, 40, 50};

        // Clone the original array
        int[] clonedArray = originalArray.clone();

        // Print original array
        System.out.println("Original Array: "
                + Arrays.toString(originalArray));

        // Print cloned array
        System.out.println("Cloned Array: "
                + Arrays.toString(clonedArray));
    }
}