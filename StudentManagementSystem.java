import java.util.*;

// This class manages all students and system operations
public class StudentManagementSystem {

    // List of all students in the system
    ArrayList<Student> students = new ArrayList<>();

    // Scanner for user input
    Scanner input = new Scanner(System.in);

    // This method adds a new student to the system
    public void addStudent() {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter Major: ");
        String major = input.nextLine();

        Student s = new Student(id, name, major);
        students.add(s);

        System.out.println("Student added successfully!");
    }

    // This method searches for a student by ID
    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    // This method adds a subject to a specific student
    public void addSubjectToStudent() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student s = searchStudent(id);

        // Check if student exists
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        input.nextLine();

        System.out.print("Enter Subject Name: ");
        String name = input.nextLine();

        System.out.print("Enter Credit Hours: ");
        int hours = input.nextInt();

        System.out.print("Enter Grade: ");
        double grade = input.nextDouble();

        Subject sub = new Subject(name, hours, grade);
        s.addSubject(sub);

        System.out.println("Subject added successfully!");
    }

    // This method displays information of a specific student
    public void displayStudent() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student s = searchStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        s.displayStudentInfo();
    }

    // This method calculates GPA for a specific student
    public void calculateGPA() {
        System.out.print("Enter Student ID: ");
        int id = input.nextInt();

        Student s = searchStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        double gpa = s.calculateGPA();

        System.out.println("GPA: " + gpa);
    }

    // This method displays all students in the system
    public void displayAllStudents() {
        for (Student s : students) {
            System.out.println(s.name + " (ID: " + s.id + ")");
        }
    }
}