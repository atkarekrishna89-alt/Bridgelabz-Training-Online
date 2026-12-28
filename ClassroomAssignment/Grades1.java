import java.util.Scanner;

public class Grades1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Take input for the number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = scanner.nextInt();

        // 2. Create a 2D array for marks [students][3 subjects]
        // Column 0: Physics, Column 1: Chemistry, Column 2: Maths
        double[][] marks = new double[numberOfStudents][3];
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        // 3. Take input for marks in physics, chemistry, and maths
        // If any mark is negative, ask for positive values and decrement the index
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

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
        }

        // 4. Calculate percentages and grades using the 2D array
        for (int i = 0; i < numberOfStudents; i++) {
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;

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

        // 5. Display the marks, percentages, and grades of each student
        System.out.println("\n--- Student Grade Report ---");
        System.out.printf("%-10s %-10s %-10s %-10s %-12s %-8s%n",
                "Student", "Physics", "Chemistry", "Maths", "Percentage", "Grade");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-11.2f%% %-8c%n",
                    (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }

        scanner.close();
    }
}
