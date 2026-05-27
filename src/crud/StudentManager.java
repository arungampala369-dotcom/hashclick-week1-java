package crud;

import java.util.*;

public class StudentManager {
    private final Map<Integer, Student> students = new LinkedHashMap<>();
    private int nextId = 1;

    public void addStudent(String name, String email, String course) {
        Student s = new Student(nextId++, name, email, course);
        students.put(s.getId(), s);
        System.out.println("Student added with ID: " + s.getId());
    }

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        printHeader();
        for (Student s : students.values()) {
            System.out.println(s);
        }
        printFooter();
    }

    public void viewById(int id) {
        Student s = students.get(id);
        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        printHeader();
        System.out.println(s);
        printFooter();
    }

    public void updateStudent(int id, String name, String email, String course) {
        Student s = students.get(id);
        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        if (!name.isBlank()) s.setName(name);
        if (!email.isBlank()) s.setEmail(email);
        if (!course.isBlank()) s.setCourse(course);
        System.out.println("Student updated successfully.");
    }

    public void deleteStudent(int id) {
        if (students.remove(id) != null) {
            System.out.println("Student with ID " + id + " deleted.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    private void printHeader() {
        System.out.println("+------+----------------------+---------------------------+-----------------+");
        System.out.println("| ID   | Name                 | Email                     | Course          |");
        System.out.println("+------+----------------------+---------------------------+-----------------+");
    }

    private void printFooter() {
        System.out.println("+------+----------------------+---------------------------+-----------------+");
    }
}
