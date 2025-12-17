# Student Grade Calculator

A simple Java program that calculates a student's total marks, percentage, and grade based on marks entered for multiple subjects.

## Features

- Input marks for multiple subjects (up to 10)
- Calculates total marks and percentage
- Assigns grade based on percentage
- Handles invalid input with error messages
- Shows pass/fail status

## Grade Scale

| Percentage | Grade |
|------------|-------|
| 90% and above | O (Outstanding) |
| 80% - 89% | A+ (Excellent) |
| 70% - 79% | A (Very Good) |
| 60% - 69% | B+ (Good) |
| 50% - 59% | B (Pass) |
| 40% - 49% | C (Below Average) |
| Below 40% | F (Fail) |

## How to Run

1. Make sure you have Java installed on your computer
2. Open terminal/command prompt
3. Navigate to the project folder
4. Compile the program:
   ```
   javac StudentGradeCalculator.java
   ```
5. Run the program:
   ```
   java StudentGradeCalculator
   ```

## Sample Output

```
===== STUDENT GRADE CALCULATOR =====

Enter number of subjects (1-10): 3

Enter marks for each subject (0-100):
  Subject 1: 85
  Subject 2: 90
  Subject 3: 78

========== YOUR RESULT ==========

Subject-wise Marks:
  Subject 1: 85/100
  Subject 2: 90/100
  Subject 3: 78/100

---------------------------------
Total Marks  : 253/300
Percentage   : 84.33%
Grade        : A+ (Excellent)
=================================

Status: PASSED

Thank you for using Student Grade Calculator!
```

## Technologies Used

- Java
- Scanner class for user input
- Exception handling for input validation

