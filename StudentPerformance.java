import java.util.Scanner;

public class StudentPerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Register Number: ");
        String regNo = sc.nextLine();
        System.out.print("Enter Marks (0-100): ");
        int marks = sc.nextInt();
        // Validation
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Marks must be between 0 and 100.");
            sc.close();
            return;
        }
        String grade;
        String remark;

        if (marks >= 90) {
            grade = "A";
            remark = "Outstanding";
        } else if (marks >= 80) {
            grade = "B";
            remark = "Excellent";
        } else if (marks >= 70) {
            grade = "C";
            remark = "Very Good";
        } else if (marks >= 60) {
            grade = "D";
            remark = "Good";
        } else if (marks >= 50) {
            grade = "E";
            remark = "Pass";
        } else {
            grade = "F";
            remark = "Fail";
        }
        System.out.println("\n----- Student Performance Report -----");
        System.out.println("Name            : " + name);
        System.out.println("Register Number : " + regNo);
        System.out.println("Marks           : " + marks);
        System.out.println("Grade           : " + grade);
        System.out.println("Remark          : " + remark);
        sc.close();
    }
}
