import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to reverse: ");
        long num = sc.nextLong();
        sc.close();

        // Count digits first so the array fits any long number (up to 19 digits)
        long temp = Math.abs(num);
        int count = (temp == 0) ? 1 : 0;
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        int[] arr = new int[count];
        int index = 0;

        if (num < 0) {
            System.out.print("-");
            num = Math.abs(num);
        }

        if (num == 0) {
            arr[index++] = 0;
        }

        // Extract digits into arr (already in reverse order)
        while (num > 0) {
            int digit = (int) (num % 10);
            arr[index] = digit;
            num = num / 10;
            index++;
        }

        // Print from 0 to index - 1
        System.out.print("Reversed number: ");
        for (int i = 0; i < index; i++) {
            System.out.print(arr[i]);
        }
    }
}
123456789