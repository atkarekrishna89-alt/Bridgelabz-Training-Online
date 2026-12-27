import java.util.Scanner;

public class PrimeFactorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        System.out.print("Prime factors: ");
        int divisor = 2;

        while (n > 1) {
            if (n % divisor == 0) {
                System.out.print(divisor + " ");
                n = n / divisor;
            } else {
                divisor++;
            }
        }

        sc.close();
    }
}
