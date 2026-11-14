package assignment_1;

import java.util.Arrays;

public class Question3 {

    public static void main(String[] args) {

        // Question 3: Remove a specific element from an array

        int[] numbers = {10, 20, 30, 40, 50};

        // Element to remove
        int elementToRemove = 30;

        // Print original array
        System.out.println("Original Array: "
                + Arrays.toString(numbers));

        // Find the element index
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == elementToRemove) {
                index = i;
                break;
            }
        }

        // Check if element exists
        if (index != -1) {

            // Create a new array
            int[] newArray = new int[numbers.length - 1];

            int j = 0;

            // Copy elements except the selected element
            for (int i = 0; i < numbers.length; i++) {

                if (i != index) {
                    newArray[j] = numbers[i];
                    j++;
                }
            }

            // Print removed element
            System.out.println("Removed Element: "
                    + elementToRemove);

            // Print array after removal
            System.out.println("Array After Removal: "
                    + Arrays.toString(newArray));

        } else {

            System.out.println("Element not found!");
        }
    }
}