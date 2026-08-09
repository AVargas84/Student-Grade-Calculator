# Student Grade Calculator

A beginner Java console program that calculates a student’s assignment average, exam average, weighted final grade, and letter grade.

## Features

* Accepts the student’s name
* Allows the user to enter any number of assignment scores
* Collects three exam grades
* Validates that all scores are between 0 and 100
* Calculates assignment and exam averages
* Calculates a weighted final grade
* Determines the corresponding letter grade
* Displays a formatted student grade report

## Grade Calculation

The final grade uses the following weights:

* Assignments: 40%
* Exams: 60%

```text
Final Grade = (Assignment Average × 0.40) + (Exam Average × 0.60)
```

## Java Concepts Practiced

* Methods
* Parameters and return values
* User input with the `Scanner` class
* Variables and data types
* `for` and `while` loops
* `if`, `else if`, and `else` statements
* Input validation
* Arithmetic calculations
* Formatted output with `printf()`

## Program Methods

| Method                   | Purpose                                                 |
| ------------------------ | ------------------------------------------------------- |
| `displayWelcome()`       | Displays the program title and introduction             |
| `getStudentName()`       | Collects and returns the student’s name                 |
| `getAssignmentAverage()` | Collects assignment scores and calculates their average |
| `getExamAverage()`       | Collects three exam grades and calculates their average |
| `calculateFinalGrade()`  | Calculates the weighted final grade                     |
| `determineLetterGrade()` | Determines the appropriate letter grade                 |
| `displayResults()`       | Displays the completed student grade report             |

## Example Output

```text
-----------------------------------------
Student Grade Calculator
Adrian Vargas
This program calculates student's grades
-----------------------------------------

Enter student's name:
Adrian Vargas

Enter how many assignments: 3

Enter score for Assignment 1: 90
Enter score for Assignment 2: 85
Enter score for Assignment 3: 95

Enter three exam grades
Exam Grade 1: 88
Exam Grade 2: 92
Exam Grade 3: 90

---------- Student Grade Report -----------

Student Name: Adrian Vargas

Assignment Average: 90.00

Exam Average: 90.00

Final Grade: 90.00

Letter Grade: A
```

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open `src/Grades.java`.
3. Click the green Run button beside the `main` method.
4. Enter the requested student information and grades in the console.

## Project Structure

```text
Student-Grade-Calculator/
├── src/
│   └── Grades.java
├── .gitignore
└── README.md
```

## 🧑🏽‍💻 Author

Adrian Vargas
