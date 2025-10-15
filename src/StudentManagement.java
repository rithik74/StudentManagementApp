import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
        System.out.println("Exiting Student Management System. Goodbye!");
    }

    private static void showMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter grade: ");
        String grade = scanner.nextLine();
        students.add(new Student(name, age, grade));
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    private static void updateStudent() {
        viewStudents();
        if (students.isEmpty()) return;
        System.out.print("Enter the student number to update: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline

        if (index >= 0 && index < students.size()) {
            Student s = students.get(index);
            System.out.print("Enter new name (" + s.getName() + "): ");
            String name = scanner.nextLine();
            System.out.print("Enter new age (" + s.getAge() + "): ");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.print("Enter new grade (" + s.getGrade() + "): ");
            String grade = scanner.nextLine();

            s.setName(name);
            s.setAge(age);
            s.setGrade(grade);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Invalid student number!");
        }
    }

    private static void deleteStudent() {
        viewStudents();
        if (students.isEmpty()) return;
        System.out.print("Enter the student number to delete: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline

        if (index >= 0 && index < students.size()) {
            students.remove(index);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Invalid student number!");
        }
    }
}
