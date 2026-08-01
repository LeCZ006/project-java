
package ipj_assg;
public class Course {

    String name;
    String[] students;
    int numberOfStudents;

    // Constructor
    public Course(String name) {
        this.name = name;
        students = new String[100];
        numberOfStudents = 0;
    }

    // Return course name
    public String getName() {
        return name;
    }

    // Add student
    public void addStudent(String student) {
        students[numberOfStudents] = student;
        numberOfStudents++;
    }

    // Return student list
    public String[] getStudents() {
        return students;
    }

    // Return number of students
    public int getNumberOfStudents() {
        return numberOfStudents;
    }
}