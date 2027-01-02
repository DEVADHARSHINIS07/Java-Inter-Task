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

public class MarksStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<MarkStudent> students = new ArrayList<>();

        while (true) {
            System.out.print("\n1.Add 2.View 3.Search 4.Exit\nChoice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                MarkStudent s = new MarkStudent();
                System.out.print("ID: ");
                s.id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                s.name = sc.nextLine();
                for (int i = 0; i < 5; i++) {
                    System.out.print(MarkStudent.SUBJECTS[i] + " mark: ");
                    s.marks[i] = sc.nextInt();
                }
                students.add(s);
                System.out.println("Student added.");
            } else if (choice == 2) {
                for (MarkStudent s : students) {
                    s.display();
                }
            } else if (choice == 3) {
                System.out.print("Search ID: ");
                int id = sc.nextInt();
                boolean found = false;
                for (MarkStudent s : students) {
                    if (s.id == id) {
                        s.display();
                        found = true;
                    }
                }
                if (!found) {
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
}