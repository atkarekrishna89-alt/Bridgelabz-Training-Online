
import java.util.Scanner;

public class practical1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            int num = numbers[i];
            int original = num;
            int sum = 0;

            while (num > 0) {

                int digit = num % 10;

                sum = sum + (digit * digit * digit);

                num = num / 10;
            }

            if (sum == original) {
                System.out.println(original + " -> Special Match");
            }
            else {
                System.out.println(original + " -> Regular");
            }
        }

        sc.close();
    }
}
