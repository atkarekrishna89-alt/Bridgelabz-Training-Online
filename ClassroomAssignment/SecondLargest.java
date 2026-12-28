import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take user input for the number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        // Handle negative inputs cleanly
        number = Math.abs(number);

        // 2. Initialize maxDigit, digits array, and index
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Edge case: if the user enters 0
        if (number == 0) {
            digits[index++] = 0;
        }

        // 3. Extract digits and dynamically resize the array when full
        while (number != 0) {
            // Check if the array is full
            if (index == maxDigit) {
                maxDigit += 10; // Increase maxDigit by 10
                int[] temp = new int[maxDigit]; // Create a larger temp array

                // Copy existing digits into the temp array
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                // Point digits reference to the new larger temp array
                digits = temp;
            }

            // Extract the last digit and store it
            digits[index] = (int) (number % 10);
            index++;

            // Remove the last digit from the number
            number /= 10;
        }

        // 4. Find the largest and second-largest digits
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // 5. Display the results
        System.out.println("Total digits stored: " + index);
        System.out.println("Array capacity (maxDigit): " + maxDigit);
        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("Second largest digit: None (all digits are the same or only one digit)");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        scanner.close();
    }
}
