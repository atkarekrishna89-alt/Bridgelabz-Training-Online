import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the total rupees paid: ");
        double paid = sc.nextDouble();
        System.out.print("Enter the ticket price: ");
        double ticket = sc.nextDouble();
        sc.close();

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        double change = paid - ticket;

        if (change < 0) {
            System.out.println("Insufficient amount paid. Short by Rs " + (int) Math.abs(change));
            return;
        } else if (change == 0) {
            System.out.println("No change to be given");
            return;
        }

        // Convert to int if dealing with whole rupees (or use Math.round for floating-point safety)
        int remainingChange = (int) Math.round(change);

        System.out.print("Change Breakdown:- ");
        for (int i = 0; i < denominations.length; i++) {
            int count = remainingChange / denominations[i];

            // Update remainingChange using the modulo (%) operator
            remainingChange = remainingChange % denominations[i];

            System.out.print(denominations[i] + " X " + count + " | ");
        }
    }
}
