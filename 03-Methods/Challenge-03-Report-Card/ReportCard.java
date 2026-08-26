import java.util.Scanner;

public class ReportCard {

    // Calculate total marks
    static int calculateTotal(int marks1, int marks2, int marks3) {
        return marks1 + marks2 + marks3;
    }

    // Calculate average
    static double calculateAverage(int total) {
        return total / 3.0;
    }

    // Calculate percentage
    static double calculatePercentage(int total) {
        return (total / 300.0) * 100;
    }

    // Calculate grade
    static char calculateGrade(double percentage) {

        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    // Check pass/fail
    static String checkResult(int marks1, int marks2, int marks3) {

        if (marks1 >= 40 && marks2 >= 40 && marks3 >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    // Display report
    static void displayReport(
            String name,
            int marks1,
            int marks2,
            int marks3,
            int total,
            double average,
            double percentage,
            char grade,
            String result) {

        System.out.println("\n========== REPORT CARD ==========");
        System.out.println("Student Name : " + name);
        System.out.println("---------------------------------");
        System.out.println("Subject 1    : " + marks1);
        System.out.println("Subject 2    : " + marks2);
        System.out.println("Subject 3    : " + marks3);
        System.out.println("---------------------------------");
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);
        System.out.println("Result       : " + result);
        System.out.println("=================================");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT REPORT CARD =====");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks for Subject 1: ");
        int marks1 = sc.nextInt();

        System.out.print("Enter marks for Subject 2: ");
        int marks2 = sc.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        int marks3 = sc.nextInt();

        int total = calculateTotal(marks1, marks2, marks3);

        double average = calculateAverage(total);

        double percentage = calculatePercentage(total);

        char grade = calculateGrade(percentage);

        String result = checkResult(marks1, marks2, marks3);

        displayReport(
                name,
                marks1,
                marks2,
                marks3,
                total,
                average,
                percentage,
                grade,
                result
        );

        sc.close();
    }
}