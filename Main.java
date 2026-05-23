import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    System.out.println("Program Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 3);
    }

    static void addStudent() {

        System.out.print("\nEnter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        students.add(new Student(name, marks));

        System.out.println("Student Added Successfully.");
    }

    static void displayReport() {

        if (students.isEmpty()) {
            System.out.println("\nNo Student Data Found.");
            return;
        }

        double total = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;

        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        System.out.println("\n===== SUMMARY REPORT =====");

        for (Student s : students) {

            total += s.marks;

            System.out.println(
                    "Name: " + s.name +
                            " | Marks: " + s.marks
            );

            if (s.marks > highest) {
                highest = s.marks;
                highestStudent = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Marks: " + lowest + " (" + lowestStudent + ")");
    }
}