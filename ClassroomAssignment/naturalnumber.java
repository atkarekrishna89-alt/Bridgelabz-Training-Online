import java.util.Scanner;

public class naturalnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        if (sc.hasNextInt()) {
            int number = sc.nextInt();

            if (number > 0) {
                long sum = (long) number * (number + 1) / 2;
                System.out.println("The sum of " + number + " natural numbers is " + sum);
            } else {
                System.out.println("The number " + number + " is not a natural number");
            }
        } else {
            String invalidInput = sc.next();
            System.out.println("The number " + invalidInput + " is not a natural number");
        }

        sc.close();
    }
}
