import java.util.ArrayList;

// This class represents a single student with their personal data and subjects
public class Student {

    // Student basic information
    int id;
    String name;
    String major;

    // List of subjects taken by the student
    ArrayList<Subject> subjects;

    // Constructor: used to create a new student object
    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.subjects = new ArrayList<>();
    }

    // This method adds a new subject to the student's subject list
    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    // This method displays all student information including subjects
    public void displayStudentInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);

        System.out.println("Subjects:");
        for (Subject s : subjects) {
            System.out.println(s.subjectName +
                    " - Grade: " + s.grade +
                    " - Credit Hours: " + s.creditHours);
        }
    }

    // This method calculates the GPA based on grades and credit hours
    public double calculateGPA() {

        double totalGrade = 0;
        int totalHours = 0;

        // Loop through all subjects and calculate total points and hours
        for (Subject s : subjects) {
            totalGrade += s.grade * s.creditHours;
            totalHours += s.creditHours;
        }

        // Avoid division by zero
        if (totalHours == 0) return 0;

        // Return GPA result
        return totalGrade / totalHours;
    }
}