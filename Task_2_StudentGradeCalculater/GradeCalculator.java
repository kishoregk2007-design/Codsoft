package Task_2_StudentGradeCalculater;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== STUDENT GRADE CALCULATOR =====");
        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter Marks for Subject " + i + ": ");
            int marks = sc.nextInt();
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks! Please enter between 0 and 100.");
                i--;
                continue;
            }
            total += marks;
        }
        double average = (double) total / subjects;
        String grade;
        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("\n===== RESULT =====");
        System.out.println("Total Marks: " + total);
        System.out.println("Average Percentage: " + average + "%");
        System.out.println("Grade: " + grade);
        sc.close();
    }
}
