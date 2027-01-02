import java.util.ArrayList;
import java.util.Scanner;

// Step 1: Student class with basic attributes
class Student {
    private final int id;
    private final String name;
    private final double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Marks: %.2f", id, name, marks);
    }
}

public class StudentManagementSystem {
    // Step 5: store data in an ArrayList
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            switch (readLine("Enter your choice: ")) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Enter 1 to 4.");
            }
        }
    }

    // Step 2: insert a record
    private static void addStudent() {
        int id = readId("Enter ID: ");
        if (findById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        String name = readLine("Enter name: ");
        while (!name.matches("[A-Za-z][A-Za-z .]*")) {
            name = readLine("Use letters only. Enter name: ");
        }

        students.add(new Student(id, name, readMarks()));
        System.out.println("Student added successfully.");
    }

    // Step 3: display all records
    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Step 4: search by ID
    private static void searchStudent() {
        Student s = findById(readId("Enter ID to search: "));
        System.out.println(s != null ? s : "Student not found.");
    }

    private static Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.exit(0); // input stream closed
        }
        return scanner.nextLine().trim();
    }

    private static int readId(String prompt) {
        while (true) {
            try {
                int id = Integer.parseInt(readLine(prompt));
                if (id > 0) {
                    return id;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Please enter a positive whole number.");
        }
    }

    private static double readMarks() {
        while (true) {
            try {
                double marks = Double.parseDouble(readLine("Enter marks (0-100): "));
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Marks must be a number from 0 to 100.");
        }
    }
}