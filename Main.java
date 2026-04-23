import java.util.Scanner;

// This is the main class that runs the program and shows the menu
public class Main {
    public static void main(String[] args) {

        // Create system object
        StudentManagementSystem system = new StudentManagementSystem();

        // Scanner for menu input
        Scanner input = new Scanner(System.in);

        int choice;

        // Menu loop (runs until user chooses exit)
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Subject to Student");
            System.out.println("3. Display Student Info");
            System.out.println("4. Calculate GPA");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            // Handle user choice
            switch (choice) {
                case 1:
                    system.addStudent();
                    break;
                case 2:
                    system.addSubjectToStudent();
                    break;
                case 3:
                    system.displayStudent();
                    break;
                case 4:
                    system.calculateGPA();
                    break;
                case 5:
                    system.displayAllStudents();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}