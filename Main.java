
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Double> grades;

    Student(String name) {
        this.name = name;
        grades = new ArrayList<>();
    }

    void addGrade(double grade) {
        grades.add(grade);
    }

    double calculateAverage() {
        double total = 0;

        for (double grade : grades) {
            total += grade;
        }

        return total / grades.size();
    }
}

public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        input.close();
    }

    static void addStudent() {

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter number of subjects: ");
        int subjects = readInteger();

        if (subjects <= 0) {
            System.out.println("Number of subjects must be positive!");
            return;
        }

        Student student = new Student(name);

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter grade for subject " + i + " (0-100): ");
            double grade = readDouble();

            if (grade < 0 || grade > 100) {
                System.out.println("Enter a grade between 0 and 100.");
                i--;
                continue;
            }

            student.addGrade(grade);
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    static void displayReport() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        int totalGrades = 0;

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student student : students) {

            System.out.println("\nStudent Name: " + student.name);
            System.out.println("Grades: " + student.grades);

            System.out.printf("Average Grade: %.2f%n",
                    student.calculateAverage());

            for (double grade : student.grades) {

                total += grade;
                totalGrades++;

                if (grade > highest) {
                    highest = grade;
                }

                if (grade < lowest) {
                    lowest = grade;
                }
            }
        }

        System.out.println("\n========== CLASS SUMMARY ==========");
        System.out.println("Total Students: " + students.size());

        System.out.printf("Class Average: %.2f%n",
                total / totalGrades);

        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
        System.out.println("===================================");
    }

    static int readInteger() {

        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    static double readDouble() {

        while (true) {
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
