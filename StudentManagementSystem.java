import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                students.add(new Student(id, name, marks));
                System.out.println("Student Added Successfully!");
                break;

            case 2:
                if (students.isEmpty()) {
                    System.out.println("No Students Found!");
                } else {
                    for (Student s : students) {
                        System.out.println(s);
                    }
                }
                break;

            case 3:
                System.out.print("Enter Student ID to Search: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Student s : students) {
                    if (s.getId() == searchId) {
                        System.out.println(s);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student Not Found!");
                }
                break;

            case 4:
                System.out.print("Enter Student ID to Delete: ");
                int deleteId = sc.nextInt();

                boolean removed = students.removeIf(s -> s.getId() == deleteId);

                if (removed) {
                    System.out.println("Student Deleted Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
                break;

            case 5:
                System.out.println("Thank You!");
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }
        }
    }
}
