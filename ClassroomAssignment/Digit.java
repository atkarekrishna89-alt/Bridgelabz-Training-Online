import java.util.Scanner;

public class Digit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take the input for a number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();
        scanner.close();

        // Handle negative numbers cleanly
        long temp = Math.abs(number);

        // 2. Find the count of digits in the number
        int count = (temp == 0) ? 1 : 0;
        long countTemp = temp;
        while (countTemp > 0) {
            countTemp /= 10;
            count++;
        }

        // 3. Find the digits in the number and save them in an array
        int[] digits = new int[count];
        if (temp == 0) {
            digits[0] = 0;
        } else {
            for (int i = count - 1; i >= 0; i--) {
                digits[i] = (int) (temp % 10);
                temp /= 10;
            }
        }

        // 4. Define a frequency array of size 10 and count each digit's frequency
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // 5. Display the frequency of each digit present in the number
        System.out.println("\n--- Digit Frequency ---");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " occurs " + frequency[i] + " time(s)");
            }
        }
    }
}
