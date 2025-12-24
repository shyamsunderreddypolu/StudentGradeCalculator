/*
 * Program: Semester Grade Point Average (SGPA) Calculator
 *
 * This program calculates the SGPA of a B.Tech student
 * using a credit-based grading system.
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class SGPACalculator {

    private static final int MAX_SUBJECTS = 11;
    private static final int SEMESTER_TOTAL_CREDITS = 20;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n===== B.TECH SGPA CALCULATOR =====\n");

        try {
            int numSubjects = getValidSubjectCount(scanner);

            int[] credits = new int[numSubjects];
            String[] grades = new String[numSubjects];
            int[] gradePoints = new int[numSubjects];
            int[] creditGradeProducts = new int[numSubjects];

            int totalCredits = 0;
            int totalCreditGrade = 0;

            System.out.println("\nEnter details for each subject:");
            System.out.println("(Grade must be one of: O, A+, A, B+, B, C, F)\n");

            for (int i = 0; i < numSubjects; i++) {
                System.out.println("Subject " + (i + 1) + ":");

                credits[i] = getValidCredits(scanner);
                grades[i] = getValidGrade(scanner);

                gradePoints[i] = mapGradeToPoint(grades[i]);
                creditGradeProducts[i] = credits[i] * gradePoints[i];

                totalCredits += credits[i];
                totalCreditGrade += creditGradeProducts[i];

                System.out.println();
            }

            if (totalCredits != SEMESTER_TOTAL_CREDITS) {
                System.out.println("Warning: Total credits entered = " + totalCredits +
                        ", but semester should have " + SEMESTER_TOTAL_CREDITS + " credits.");
                System.out.println("SGPA will still be calculated using the entered total credits.\n");
            }

            double sgpa;
            if (totalCredits == 0) {
                sgpa = 0.0;
            } else {
                sgpa = (double) totalCreditGrade / totalCredits;
            }

            displayResults(credits, grades, gradePoints, creditGradeProducts, totalCredits, sgpa);

        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("\nThank you for using the SGPA Calculator!");
        }
    }

    private static int getValidSubjectCount(Scanner scanner) {

        int count = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter number of subjects (1-" + MAX_SUBJECTS + "): ");
                count = scanner.nextInt();

                if (count <= 0) {
                    System.out.println("Error: Number of subjects must be greater than 0. Try again.\n");
                } else if (count > MAX_SUBJECTS) {
                    System.out.println("Error: Maximum " + MAX_SUBJECTS + " subjects allowed. Try again.\n");
                } else {
                    valid = true;
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer number. Try again.\n");
                scanner.nextLine(); // clear wrong input
            }
        }

        return count;
    }

    private static int getValidCredits(Scanner scanner) {

        int credit = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("  Enter credits (0-4): ");
                credit = scanner.nextInt();

                if (credit < 0 || credit > 4) {
                    System.out.println("  Error: Credits must be between 0 and 4. Try again.");
                } else {
                    valid = true;
                }

            } catch (InputMismatchException e) {
                System.out.println("  Error: Please enter a valid integer for credits. Try again.");
                scanner.nextLine(); // clear wrong input
            }
        }

        return credit;
    }

    private static String getValidGrade(Scanner scanner) {

        String grade;
        boolean valid = false;

        scanner.nextLine(); // clear any leftover newline

        while (!valid) {
            System.out.print("  Enter grade (O, A+, A, B+, B, C, F): ");
            grade = scanner.nextLine().trim().toUpperCase();

            int point = mapGradeToPoint(grade);

            if (point == -1) {
                System.out.println("  Error: Invalid grade. Please enter one of O, A+, A, B+, B, C, F.");
            } else {
                return grade;
            }
        }

        return "F";
    }

    private static int mapGradeToPoint(String grade) {
        switch (grade) {
            case "O":
                return 10;
            case "A+":
                return 9;
            case "A":
                return 8;
            case "B+":
                return 7;
            case "B":
                return 6;
            case "C":
                return 5;
            case "F":
                return 0;
            default:
                return -1;
        }
    }

    private static void displayResults(
            int[] credits,
            String[] grades,
            int[] gradePoints,
            int[] creditGradeProducts,
            int totalCredits,
            double sgpa) {

        System.out.println("SGPA REPORT CARD");
        System.out.println("\nSubject-wise Details:");
        System.out.println("Sub\tCredits\tGrade\tGrade Point\tCredit×Point");

        for (int i = 0; i < credits.length; i++) {
            System.out.println(
                    (i + 1) + "\t"
                            + credits[i] + "\t"
                            + grades[i] + "\t"
                            + gradePoints[i] + "\t\t"
                            + creditGradeProducts[i]);
        }

        System.out.println("Total Credits             : " + totalCredits);
        System.out.printf("Semester SGPA             : %.2f\n", sgpa);

        if (sgpa >= 5.0) {
            System.out.println("Status                    : PASSED");
        } else {
            System.out.println("Status                    : FAILED (SGPA < 5.0)");
        }

    }
}

