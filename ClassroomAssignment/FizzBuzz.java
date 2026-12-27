import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        sc.close();

        // Check if the input is a positive integer
        if (num <= 0) {
            System.out.println("Please enter a valid positive integer.");
            return;
        }

        // Create a String array of size num + 1 to store results from 0 to num
        String[] results = new String[num + 1];

        // Loop from 0 to num and populate the array
        for (int i = 0; i <= num; i++) {
            if (i == 0) {
                results[i] = "0"; // Avoid treating 0 as a multiple of 3 or 5
            } else if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Loop again to display the results by index position
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }
    }
}
