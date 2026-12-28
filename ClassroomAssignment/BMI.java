import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Hint a: Take input for a number of persons
        System.out.print("Enter the number of persons: ");
        int numberOfPersons = scanner.nextInt();

        // Hint b: Create arrays to store weight, height, BMI, and weight status
        double[] weight = new double[numberOfPersons];
        double[] height = new double[numberOfPersons];
        double[] bmi = new double[numberOfPersons];
        String[] status = new String[numberOfPersons];

        // Hint c: Take input for the weight and height (in cm) of the persons
        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nEnter details for Person " + (i + 1) + ":");
            System.out.print("Weight (in kg): ");
            weight[i] = scanner.nextDouble();

            System.out.print("Height (in cm): ");
            height[i] = scanner.nextDouble();
        }

        // Hint d & f: Convert cm to meters, calculate BMI, and determine status
        for (int i = 0; i < numberOfPersons; i++) {
            double heightInMeters = height[i] / 100.0;
            bmi[i] = weight[i] / (heightInMeters * heightInMeters);

            if (bmi[i] <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi[i] < 25.0) {
                status[i] = "Normal";
            } else if (bmi[i] < 40.0) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Hint e: Display the height, weight, BMI, and weight status of each person
        System.out.println("\n--- Team BMI Report ---");
        System.out.printf("%-10s %-12s %-12s %-10s %-15s%n", "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.printf("%-10d %-12.2f %-12.2f %-10.2f %-15s%n", 
                (i + 1), height[i], weight[i], bmi[i], status[i]);
        }

        scanner.close();
    }
}
