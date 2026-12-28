import java.util.Scanner;

public class BMI2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take input for the number of persons
        System.out.print("Enter the number of persons: ");
        int number = scanner.nextInt();

        while (number <= 0) {
            System.out.print("Please enter a positive number of persons: ");
            number = scanner.nextInt();
        }

        // 2. Create 2D array for [weight, height, BMI] and 1D array for weightStatus
        // Column 0: Weight (kg), Column 1: Height (cm), Column 2: BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // 3. Take input for weight and height, validating for positive values
        for (int i = 0; i < number; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");

            System.out.print("Weight (in kg): ");
            double weight = scanner.nextDouble();
            while (weight <= 0) {
                System.out.print("Invalid input. Please enter a positive weight (in kg): ");
                weight = scanner.nextDouble();
            }
            personData[i][0] = weight;

            System.out.print("Height (in cm): ");
            double height = scanner.nextDouble();
            while (height <= 0) {
                System.out.print("Invalid input. Please enter a positive height (in cm): ");
                height = scanner.nextDouble();
            }
            personData[i][1] = height;
        }

        // 4. Calculate BMI and determine weight status
        for (int i = 0; i < number; i++) {
            double weight = personData[i][0];
            double heightInMeters = personData[i][1] / 100.0;

            double bmi = weight / (heightInMeters * heightInMeters);
            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // 5. Display height, weight, BMI, and status of each person
        System.out.println("\n--- Team BMI Report ---");
        System.out.printf("%-10s %-12s %-12s %-10s %-15s%n", "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < number; i++) {
            System.out.printf("%-10d %-12.2f %-12.2f %-10.2f %-15s%n",
                    (i + 1), personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        scanner.close();
    }
}
