import java.util.ArrayList;
import java.util.Scanner;

class MarkStudent {
    static final String[] SUBJECTS = { "Maths", "Python", "Java", "DSA", "DBMS" };
    int id;
    String name;
    int[] marks = new int[5]; // 5 subject marks

    int total() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum;
    }

    void display() {
        System.out.print("ID: " + id + " | Name: " + name);
        for (int i = 0; i < 5; i++) {
            System.out.print(" | " + SUBJECTS[i] + ": " + marks[i]);
        }
        System.out.println(" | Total: " + total() + " | Average: " + total() / 5.0);
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<MarkStudent> students = new ArrayList<>();

        while (true) {
            System.out.print("\n1.Add 2.View 3.Search 4.Exit\nChoice: ");
            int choice = readInt(sc, "", 1, 4);

            if (choice == 1) {
                MarkStudent s = new MarkStudent();
                while (true) {
                    s.id = readInt(sc, "ID: ", 1, Integer.MAX_VALUE);
                    if (find(students, s.id) == null) {
                        break;
                    }
                    System.out.println("ID already exists. Enter another ID.");
                }
                System.out.print("Name: ");
                s.name = sc.nextLine().trim();
                while (!s.name.matches("[A-Za-z][A-Za-z .]*")) {
                    System.out.print("Use letters only. Name: ");
                    s.name = sc.nextLine().trim();
                }
                for (int i = 0; i < 5; i++) {
                    s.marks[i] = readInt(sc, MarkStudent.SUBJECTS[i] + " mark: ", 0, 100);
                }
                students.add(s);
                System.out.println("Student added.");
            } else if (choice == 2) {
                for (MarkStudent s : students) {
                    s.display();
                }
            } else if (choice == 3) {
                MarkStudent s = find(students, readInt(sc, "Search ID: ", 1, Integer.MAX_VALUE));
                if (s != null) {
                    s.display();
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    static MarkStudent find(ArrayList<MarkStudent> students, int id) {
        for (MarkStudent s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    // keeps asking until a whole number between min and max is typed
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // not a number
            }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }
}