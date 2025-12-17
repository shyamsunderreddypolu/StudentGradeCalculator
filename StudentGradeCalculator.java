/*
 * Program: Student Grade Calculator
 * 
 * This program helps to calculate a student's grade.
 * It takes marks of different subjects as input from the user,
 * then calculates the total marks, percentage and gives a grade.
 */

import java.util.InputMismatchException;  // needed to catch wrong input type
import java.util.Scanner;                  // needed to take input from user

// This is my custom exception class for handling invalid marks
// I created this to show specific error messages when marks are wrong
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

// Main class - 
public class StudentGradeCalculator {

    private static final int MIN_MARKS = 0;      // minimum marks possible
    private static final int MAX_MARKS = 100;    // maximum marks possible
    private static final int MAX_SUBJECTS = 10;  // maximum subjects allowed

    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n===== STUDENT GRADE CALCULATOR =====\n");

        // Using try-catch to handle any errors that might occur
        try {
            
            // First, ask user how many subjects they have
            int numSubjects = getValidSubjectCount(scanner);

            // Creating an array to store marks of each subject
            int[] marks = new int[numSubjects];
            
            // This will store the sum of all marks
            int totalMarks = 0;

            // Now asking marks for each subject one by one
            System.out.println("\nEnter marks for each subject (0-100):");
            
            // Using loop to get marks for all subjects
            for (int i = 0; i < numSubjects; i++) {
                marks[i] = getValidMarks(scanner, i + 1);  // get marks for subject
                totalMarks += marks[i];                     // add to total
            }

            // Calculating percentage
            // Formula: (total marks obtained / total possible marks) * 100
            double percentage = (double) totalMarks / (numSubjects * MAX_MARKS) * 100;

            // Getting the grade based on percentage
            String grade = calculateGrade(percentage);

            // Finally, showing all the results to user
            displayResults(marks, totalMarks, percentage, grade);

        } catch (Exception e) {
            // If any error occurs, show error message
            System.out.println("\nError: " + e.getMessage());
        } finally {
            // This block always runs, even if there's an error
            // Closing the scanner to free up memory
            scanner.close();
            System.out.println("\nThank you for using Student Grade Calculator!");
        }
    }

    // This method asks user for number of subjects and validates it
    private static int getValidSubjectCount(Scanner scanner) throws InvalidMarksException {
        
        int count = 0;
        boolean valid = false;  // flag to check if input is valid

        // Keep asking until user enters valid input
        while (!valid) {
            try {
                System.out.print("Enter number of subjects (1-" + MAX_SUBJECTS + "): ");
                count = scanner.nextInt();

                // Check if number is too small
                if (count <= 0) {
                    System.out.println("Error: Must be greater than 0. Try again.");
                } 
                // Check if number is too big
                else if (count > MAX_SUBJECTS) {
                    System.out.println("Error: Maximum " + MAX_SUBJECTS + " subjects allowed. Try again.");
                } 
                // If everything is okay
                else {
                    valid = true;  // exit the loop
                }
                
            } catch (InputMismatchException e) {
                // This happens when user enters letters instead of numbers
                System.out.println("Error: Please enter a valid number. Try again.");
                scanner.nextLine();  // clear the wrong input from scanner
            }
        }
        
        return count;
    }

    // This method asks user for marks and makes sure they are valid (0-100)
    private static int getValidMarks(Scanner scanner, int subjectNum) {
        
        int marks = 0;
        boolean valid = false;

        // Keep asking until user enters valid marks
        while (!valid) {
            try {
                System.out.print("  Subject " + subjectNum + ": ");
                marks = scanner.nextInt();

                // Check if marks are in valid range (0 to 100)
                if (marks < MIN_MARKS || marks > MAX_MARKS) {
                    System.out.println("  Error: Marks must be between 0-100. Try again.");
                } else {
                    valid = true;  // marks are valid, exit loop
                }
                
            } catch (InputMismatchException e) {
                // User entered something that's not a number
                System.out.println("  Error: Please enter a valid number. Try again.");
                scanner.nextLine();  // clear the bad input
            }
        }
        
        return marks;
    }

    // This method returns the grade based on percentage
    // Grade Scale:
    //   90% and above = O (Outstanding)
    //   80% to 89%    = A+ (Excellent)
    //   70% to 79%    = A (Very Good)
    //   60% to 69%    = B+ (Good)
    //   50% to 59%    = B (Pass)
    //   40% to 49%    = C (Below Average)
    //   Below 40%     = F (Fail)
    public static String calculateGrade(double percentage) {
        
        if (percentage >= 90) {
            return "O (Outstanding)";
        } 
        else if (percentage >= 80) {
            return "A+ (Excellent)";
        } 
        else if (percentage >= 70) {
            return "A (Very Good)";
        } 
        else if (percentage >= 60) {
            return "B+ (Good)";
        } 
        else if (percentage >= 50) {
            return "B (Pass)";
        } 
        else if (percentage >= 40) {
            return "C (Below Average)";
        } 
        else {
            return "F (Fail)";
        }
    }

    // This method displays all the results in a nice format
    private static void displayResults(int[] marks, int total, double percentage, String grade) {
        
        // Print header
        System.out.println("\n========== YOUR RESULT ==========");
        
        // Show marks for each subject
        System.out.println("\nSubject-wise Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("  Subject " + (i + 1) + ": " + marks[i] + "/100");
        }

        // Show total, percentage and grade
        System.out.println("\n---------------------------------");
        System.out.println("Total Marks  : " + total + "/" + (marks.length * 100));
        System.out.printf("Percentage   : %.2f%%\n", percentage);  // showing 2 decimal places
        System.out.println("Grade        : " + grade);
        System.out.println("=================================");

        // Show if student passed or failed
        // 40% is the passing marks
        if (percentage >= 40) {
            System.out.println("\nStatus: PASSED");
        } else {
            System.out.println("\nStatus: FAILED");
        }
    }
}
