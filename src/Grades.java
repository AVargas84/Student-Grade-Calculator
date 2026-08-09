import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        displayWelcome();

        String studentName = getStudentName(scanner);

        double assignmentAverage = getAssignmentAverage(scanner);

        double examAverage = getExamAverage(scanner);

        double finalGrade = calculateFinalGrade(assignmentAverage, examAverage);

        char letterGrade = determineLetterGrade(finalGrade);

        displayResults(studentName, assignmentAverage, examAverage, finalGrade, letterGrade);

        scanner.close();

    }

    // Displays the welcome message.
    static void displayWelcome() {
        System.out.println("-----------------------------------------");
        System.out.println("Student Grade Calculator");
        System.out.println("Adrian Vargas");
        System.out.println("This program calculates student's grades");
        System.out.println("-----------------------------------------\n");
    }

    // Prompts user to enter student's name
    // and returns the name as a String.
    static String getStudentName(Scanner scanner) {
        System.out.println("Enter student's name: ");
        String studentName = scanner.nextLine();
        return studentName;

    }

    // Prompts user to enter the amount of assignments
    // verifies the assignments are greater than 0 and
    // iterates number of assignments and returns the
    // assignment average.
    static double getAssignmentAverage(Scanner scanner) {

        int numberOfAssignments;
        double sum = 0;
        double score;

        System.out.print("\nEnter how many assignments: ");
        numberOfAssignments = scanner.nextInt();

        while (numberOfAssignments <= 0) {
            System.out.print("Invalid. Enter how many assignments greater than 0: ");
            numberOfAssignments = scanner.nextInt();
        }

        for (int i = 1; i <= numberOfAssignments; i++) {
            System.out.print("\nEnter score for Assignment " + i + ": ");
            score = scanner.nextDouble();

            while (score < 0 || score > 100) {
                System.out.print("Invalid. Enter a score (0 - 100): ");
                score = scanner.nextDouble();
            }

            sum += score;
        }

        return sum / numberOfAssignments;
    }

    // Prompts user to enter two exam grades
    // iterate and verify exam grades
    // returns the exam average.
    static double getExamAverage(Scanner scanner) {
        double examGrade;
        double sum = 0;

        System.out.println("\nEnter three exam grades");

        for (int i = 1; i <= 3; i++) {
            System.out.print("Exam Grade " + i + ": ");
            examGrade = scanner.nextDouble();

            while (examGrade < 0 || examGrade > 100) {
                System.out.print("Invalid. Enter exam grade (0 - 100): ");
                examGrade = scanner.nextDouble();
            }

            sum += examGrade;

        }
        return sum / 3;
    }

    // calculates assignment average and exam average
    // returns final grade
    static double calculateFinalGrade(double assignmentAverage, double examAverage) {

        double finalGrade = (assignmentAverage * 0.40) + (examAverage * 0.60);
        return finalGrade;
    }

    // checking if the condition is true and
    // return a letter grade.
    static char determineLetterGrade(double finalGrade){

        char letterGrade;

        if (finalGrade >= 90) {
            letterGrade = 'A';
        }
            else if (finalGrade >= 80){
                letterGrade = 'B';
        }
            else if (finalGrade >= 70){
                letterGrade = 'C';
        }
            else if (finalGrade >= 60){
                letterGrade = 'D';
        }
            else {
            letterGrade = 'F';
        }

            return letterGrade;
    }

    // displays/ prints the parameter arguments.
     static void displayResults(String studentName, double assignmentAverage, double examAverage,
                         double finalGrade, char letterGrade){

        System.out.println("\n---------- Student Grade Report -----------\n");
        System.out.println("Student Name: " + studentName);
        System.out.printf("\nAssignment Average: %.2f%n", assignmentAverage);
        System.out.printf("\nExam Average: %.2f%n", examAverage);
        System.out.printf("\nFinal Grade: %.2f%n", finalGrade);
        System.out.println("\nLetter Grade: " + letterGrade);

    }
}