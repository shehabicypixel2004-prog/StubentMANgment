// This class represents a subject taken by a student
public class Subject {

    // Subject details
    String subjectName;
    int creditHours;
    double grade;

    // Constructor: used to create a new subject object
    public Subject(String subjectName, int creditHours, double grade) {
        this.subjectName = subjectName;
        this.creditHours = creditHours;
        this.grade = grade;
    }
}