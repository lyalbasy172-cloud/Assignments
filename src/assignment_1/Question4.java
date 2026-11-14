package assignment_1;

import java.util.Arrays;

public class Question4 {

    public static void main(String[] args) {

        // Question 4: Reverse an array

        int[] numbers = {10, 20, 30, 40, 50};

        // Print original array
        System.out.println("Original Array: "
                + Arrays.toString(numbers));

        // Reverse the array
        for (int i = 0; i < numbers.length / 2; i++) {

            // Store current element temporarily
            int temp = numbers[i];

            // Swap elements
            numbers[i] = numbers[numbers.length - 1 - i];

            numbers[numbers.length - 1 - i] = temp;
        }

        // Print reversed array
        System.out.println("Reversed Array: "
                + Arrays.toString(numbers));
    }
}