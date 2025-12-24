## B.Tech SGPA Calculator

A simple Java console application that calculates the **Semester Grade Point Average (SGPA)** of a B.Tech student using a **credit-based grading system**.

### Features

- **Input number of subjects** (1–11)
- **Per‑subject inputs**:
  - Credits for each subject (0–4)
  - Letter grade for each subject (`O, A+, A, B+, B, C, F`)
- **Automatic mapping** of grade to grade‑points
- **Computes**:
  - Total credits entered
  - Sum of `credit × gradePoint`
  - Final SGPA
- **Grade validation** with clear error messages for invalid entries
- **Pass/Fail status** based on SGPA (Pass if SGPA ≥ 5.0)
- Warns if total entered credits differ from the expected semester total (20 credits)

### Grade–Point Mapping

| Grade | Description   | Grade Point |
|-------|---------------|------------:|
| O     | Outstanding   | 10          |
| A+    | Excellent     | 9           |
| A     | Very Good     | 8           |
| B+    | Good          | 7           |
| B     | Pass          | 6           |
| C     | Below Average | 5           |
| F     | Fail          | 0           |

### How to Run

1. Make sure you have **Java** (JDK) installed on your computer.
2. Open **Command Prompt/Terminal**.
3. Navigate to the project folder:
   ```bash
   cd path/to/StudentGradeCalculator
   ```
4. Compile the program:
   ```bash
   javac SGPACalculator.java
   ```
5. Run the program:
   ```bash
   java SGPACalculator
   ```

### Sample Output

```text
===== B.TECH SGPA CALCULATOR =====

Enter number of subjects (1-11): 10

Enter details for each subject:
(Grade must be one of: O, A+, A, B+, B, C, F)

Subject 1:
  Enter credits (0-4): 4
  Enter grade (O, A+, A, B+, B, C, F): O

Subject 2:
  Enter credits (0-4): 3
  Enter grade (O, A+, A, B+, B, C, F): A

Subject 3:
  Enter credits (0-4): 3
  Enter grade (O, A+, A, B+, B, C, F): A+

Subject 4:
  Enter credits (0-4): 3
  Enter grade (O, A+, A, B+, B, C, F): O

Subject 5:
  Enter credits (0-4): 2
  Enter grade (O, A+, A, B+, B, C, F): O

Subject 6:
  Enter credits (0-4): 0
  Enter grade (O, A+, A, B+, B, C, F): A

Subject 7:
  Enter credits (0-4): 1
  Enter grade (O, A+, A, B+, B, C, F): O

Subject 8:
  Enter credits (0-4): 2
  Enter grade (O, A+, A, B+, B, C, F): O

Subject 9:
  Enter credits (0-4): 1
  Enter grade (O, A+, A, B+, B, C, F): A+

Subject 10:
  Enter credits (0-4): 1
  Enter grade (O, A+, A, B+, B, C, F): O

SGPA REPORT CARD

Subject-wise Details:
Sub	Credits	Grade	Grade Point	Credit×Point
1	4	O	10		40
2	3	A	8		24
3	3	A+	9		27
4	3	O	10		30
5	2	O	10		20
6	0	A	8		0
7	1	O	10		10
8	2	O	10		20
9	1	A+	9		9
10	1	O	10		10

Total Credits             : 20
Semester SGPA             : 9.50
Status                    : PASSED

Thank you for using the SGPA Calculator!
```

### Technologies Used

- **Java**
- **Scanner** class for user input
- **Exception handling** for robust input validation
