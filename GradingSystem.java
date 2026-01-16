package gradingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class GradingSystem {

    // Scanner to read user input
    static Scanner sc = new Scanner(System.in);

    // ArrayList to store multiple students
    static ArrayList<Student> students = new ArrayList<>();

    // Inner class to represent a student
    static class Student {
        String id;
        String name;
        double average;
        String remark;

        Student(String id, String name, double average, String remark) {
            this.id = id;
            this.name = name;
            this.average = average;
            this.remark = remark;
        }
    }

    // Function to calculate average
    static double getAverage(double g1, double g2, double g3) {
        return (g1 + g2 + g3) / 3;
    }

    // Function to determine remark
    static String getRemark(double avg) {
        if (avg >= 90) return "Excellent";
        else if (avg >= 80) return "Very Good";
        else if (avg >= 70) return "Good";
        else if (avg >= 60) return "Needs Improvement";
        else return "Fail";
    }

    // Add a new student
    static void addStudent() {
        System.out.print("Enter ID Number: ");
        String id = sc.next();

        sc.nextLine(); // clear buffer
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Grade 1: ");
        double g1 = sc.nextDouble();
        System.out.print("Enter Grade 2: ");
        double g2 = sc.nextDouble();
        System.out.print("Enter Grade 3: ");
        double g3 = sc.nextDouble();

        // Validate grades
        if (g1 < 0 || g1 > 100 || g2 < 0 || g2 > 100 || g3 < 0 || g3 > 100) {
            System.out.println("Grades must be between 0 and 100.\n");
            return;
        }

        double avg = getAverage(g1, g2, g3);
        String remark = getRemark(avg);

        students.add(new Student(id, name, avg, remark));

        System.out.println("Student added successfully!\n");
    }

    // View all students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.\n");
            return;
        }

        System.out.println("----------------------------------------------");
        System.out.println("ID\tName\t\tAverage\tRemark");
        System.out.println("----------------------------------------------");

        for (Student s : students) {
            System.out.printf("%s\t%s\t%.2f\t%s\n", s.id, s.name, s.average, s.remark);
        }
        System.out.println("----------------------------------------------\n");
    }

    // Main menu
    static void showMenu() {
        OUTER:
        while (true) {
            System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> {
                    System.out.println("Goodbye!");
                    break OUTER;
                }
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        showMenu();
    }
}
