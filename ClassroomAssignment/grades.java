import java.util.Scanner;

public class grades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Hint a: Take input for the number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = scanner.nextInt();

        // Hint b: Create arrays to store marks, percentages, and grades of the students
        double[] physics = new double[numberOfStudents];
        double[] chemistry = new double[numberOfStudents];
        double[] maths = new double[numberOfStudents];
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        // Hint c: Take input for marks in physics, chemistry, and maths
        // If marks are negative, ask for positive values and decrement the index
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + " (out of 100):");

            System.out.print("Physics: ");
            double p = scanner.nextDouble();
            System.out.print("Chemistry: ");
            double c = scanner.nextDouble();
            System.out.print("Maths: ");
            double m = scanner.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Invalid input! Marks cannot be negative. Please enter positive values.");
                i--; // Decrement index to re-enter marks for the same student
                continue;
            }

            physics[i] = p;
            chemistry[i] = c;
            maths[i] = m;
        }

        // Hint d: Calculate the percentage and grade of the students based on the percentage
        for (int i = 0; i < numberOfStudents; i++) {
            percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;

            if (percentages[i] >= 80.0) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70.0) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60.0) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50.0) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40.0) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }

        // Hint e: Display the marks, percentages, and grades of each student
        System.out.println("\n--- Student Grade Report ---");
        System.out.printf("%-10s %-10s %-10s %-10s %-12s %-8s%n",
                "Student", "Physics", "Chemistry", "Maths", "Percentage", "Grade");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-11.2f%% %-8c%n",
                    (i + 1), physics[i], chemistry[i], maths[i], percentages[i], grades[i]);
        }

        scanner.close();
    }
}
