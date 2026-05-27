package crud;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("  Student Management System  ");
        System.out.println("==============================");

        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> createStudent();
                case 2 -> manager.viewAll();
                case 3 -> {
                    int id = readInt("Enter student ID: ");
                    manager.viewById(id);
                }
                case 4 -> updateStudent();
                case 5 -> {
                    int id = readInt("Enter student ID to delete: ");
                    manager.deleteStudent(id);
                }
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. View Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private static void createStudent() {
        String name = readString("Enter name: ");
        String email = readString("Enter email: ");
        String course = readString("Enter course: ");
        manager.addStudent(name, email, course);
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        System.out.println("(Press Enter to keep existing value)");
        String name = readString("New name: ");
        String email = readString("New email: ");
        String course = readString("New course: ");
        manager.updateStudent(id, name, email, course);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
