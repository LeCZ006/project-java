package ipj_assg;
import java.util.Scanner;
public class Course2 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        Course[] course = new Course[10];
        int courseCount = 0;
        int totalStudents = 0;
        int userInput;
        do {
            System.out.print("==============================================\n");
            System.out.print("----------------COURSE MANAGER----------------\n");
            System.out.print("==============================================\n");
            System.out.print("1. Add Course(Class Name)\n");
            System.out.print("2. Add Student to Course(Student Name)\n");
            System.out.print("3. Search Course Name\n");
            System.out.print("4. View Course and Students\n");
            System.out.print("5. View Student Count in Course\n");
            System.out.print("6. View All Count\n");
            System.out.print("0. Exit\n");
            System.out.print("==============================================\n");

            System.out.print("Enter your choice : ");
            userInput = kb.nextInt();
            kb.nextLine();
            switch (userInput) {

                case 1:
                    System.out.print("Enter Course Name : ");
                    String courseName = kb.nextLine();
                        //'new Course(courseName);'go in another page to find
                        //find in same package2
                    course[courseCount] = new Course(courseName);
                    courseCount++;
                    System.out.println("Course Added Successfully.\n");
                    break;

                case 2:
                    System.out.print("Enter Course Name : ");
                    courseName = kb.nextLine();
                    boolean found = false;
                    for (int i = 0; i < courseCount; i++) {
                        if (course[i].getName().equalsIgnoreCase(courseName)) {
                            System.out.print("Enter Student Name : ");
                            String student = kb.nextLine();
                            course[i].addStudent(student);
                            totalStudents++;
                            System.out.println("Student Added Successfully.\n");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Course Not Found.\n");
                    }
                    break;

                case 3:
                    System.out.print("Enter Course Name : ");
                    courseName = kb.nextLine();
                    found = false;
                    for (int i = 0; i < courseCount; i++) {
                        if (course[i].getName().equalsIgnoreCase(courseName)) {
                            System.out.println("Course Found.");
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Course Not Found.");
                    }
                    break;

                case 4:
                    for (int i = 0; i < courseCount; i++) {
                        System.out.println("\nCourse : " + course[i].getName());
                        String[] list = course[i].getStudents();
                        for (int j = 0; j < course[i].getNumberOfStudents(); j++) {
                            System.out.println("Student Name: "+list[j]);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Course Name : ");
                    courseName = kb.nextLine();
                    found = false;
                    for (int i = 0; i < courseCount; i++) {
                        if (course[i].getName().equalsIgnoreCase(courseName)) {
                            System.out.println("Number of Students : "
                                    + course[i].getNumberOfStudents());
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Course Not Found.");
                    }
                    break;
                case 6:
                    System.out.println("Number of Courses : " + courseCount);
                    System.out.println("Total Students : " + totalStudents);
                    break;
                case 0:
                    System.out.println("Program is terminated...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (userInput != 0);
    }
}


