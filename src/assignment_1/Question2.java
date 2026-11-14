package assignment_1;

import java.util.Arrays;
import java.util.Random;

public class Question2 {

    public static void main(String[] args) {

        // Question 2: Remove a random element from an array

        int[] numbers = {10, 20, 30, 40, 50};

        // Print original array
        System.out.println("Original Array: "
                + Arrays.toString(numbers));

        // Generate random index
        Random random = new Random();
        int randomIndex = random.nextInt(numbers.length);

        // Print removed element
        System.out.println("Removed Element: "
                + numbers[randomIndex]);

        // Create new array
        int[] newArray = new int[numbers.length - 1];

        int j = 0;

        // Copy elements except removed element
        for (int i = 0; i < numbers.length; i++) {

            if (i != randomIndex) {
                newArray[j] = numbers[i];
                j++;
            }}

        // Print array after removal
        System.out.println("Array After Removal: "+ Arrays.toString(newArray));
    }}