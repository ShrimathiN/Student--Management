
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100];
    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateMarks();
                    break;
                case 5:
                    findTopper();
                    break;
                case 6:
                    passedStudents();
                    break;
                case 7:
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);
    }

    // Add Student
    static void addStudent() {

        if (count == 100) {
            System.out.println("Array is Full");
            return;
        }

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (id <= 0) {
            System.out.println("Invalid ID");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                System.out.println("Duplicate ID");
                return;
            }
        }

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        if (name.trim().isEmpty() || dept.trim().isEmpty()) {
            System.out.println("Invalid Details");
            return;
        }

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
            return;
        }

        students[count] = new Student(id, name, dept, marks);
        count++;

        System.out.println("Student Added Successfully");
    }

    // Display Students
    static void displayStudents() {

        if (count == 0) {
            System.out.println("No Records Found");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].display();
            System.out.println("----------------");
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                students[i].display();
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    // Update Marks
    static void updateMarks() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {

                System.out.print("Enter New Marks: ");
                double marks = sc.nextDouble();

                if (marks >= 0 && marks <= 100) {
                    students[i].setMarks(marks);
                    System.out.println("Marks Updated");
                } else {
                    System.out.println("Invalid Marks");
                }

                return;
            }
        }

        System.out.println("Student Not Found");
    }

    // Find Topper
    static void findTopper() {

        if (count == 0) {
            System.out.println("No Records Found");
            return;
        }

        int top = 0;

        for (int i = 1; i < count; i++) {
            if (students[i].getMarks() > students[top].getMarks()) {
                top = i;
            }
        }

        System.out.println("Topper Details:");
        students[top].display();
    }

    // Passed Students
    static void passedStudents() {

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getMarks() >= 40) {
                students[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Students Passed");
        }
    }
}
