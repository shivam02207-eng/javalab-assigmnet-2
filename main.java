
import java.util.HashMap;
import java.util.Scanner;

// ABSTRACT CLASS
abstract class Person {
    protected String name;
    protected String email;

    public Person() {}

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo(); // abstract method
}

// STUDENT CLASS (Inheritance + Overriding + Overloading)
class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    public Student() {}

    public Student(int rollNo, String name, String email, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else grade = 'D';
    }

    // Method Overloading
    public void displayInfo(boolean showMarks) {
        displayInfo();
        if (showMarks) System.out.println("Marks: " + marks + "  Grade: " + grade);
    }

    // Method Overriding
    @Override
    public void displayInfo() {
        System.out.println("\nStudent Info:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
    }

    // Getters & Setters
    public int getRollNo() { return rollNo; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; calculateGrade(); }
}

// INTERFACE
interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int rollNo);
    void updateStudent(int rollNo);
    Student searchStudent(int rollNo);
    void viewAllStudents();
}

// CLASS IMPLEMENTING INTERFACE
class StudentManager implements RecordActions {
    private HashMap<Integer, Student> list = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    @Override
    public void addStudent(Student s) {
        if (list.containsKey(s.getRollNo())) {
            System.out.println("⚠ Student with this Roll No already exists!");
        } else {
            list.put(s.getRollNo(), s);
            System.out.println("✔ Student Added Successfully!");
        }
    }

    @Override
    public void deleteStudent(int rollNo) {
        if (list.remove(rollNo) != null)
            System.out.println("✔ Student Deleted Successfully!");
        else
            System.out.println("⚠ Student Not Found!");
    }

    @Override
    public void updateStudent(int rollNo) {
        Student s = list.get(rollNo);
        if (s == null) {
            System.out.println("⚠ Student Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        s.setName(sc.nextLine());
        System.out.print("Enter New Email: ");
        s.setEmail(sc.nextLine());
        System.out.print("Enter New Course: ");
        s.setCourse(sc.nextLine());
        System.out.print("Enter New Marks: ");
        s.setMarks(sc.nextDouble());
        sc.nextLine();

        System.out.println("✔ Student Updated Successfully!");
    }

    @Override
    public Student searchStudent(int rollNo) {
        return list.get(rollNo);
    }

    @Override
    public void viewAllStudents() {
        if (list.isEmpty()) {
            System.out.println("⚠ No Student Records Available!");
            return;
        }
        for (Student s : list.values())
            s.displayInfo(true);
    }
}

// MAIN CLASS
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        int choice;

        while (true) {
            System.out.println("\n====== Student Management Menu ======");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Roll No: ");
                    int roll = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    sm.addStudent(new Student(roll, name, email, course, marks));
                    break;

                case 2:
                    System.out.print("Enter Roll No to Delete: ");
                    sm.deleteStudent(sc.nextInt());
                    sc.nextLine();
                    break;

                case 3:
                    System.out.print("Enter Roll No to Update: ");
                    sm.updateStudent(sc.nextInt());
                    sc.nextLine();
                    break;

                case 4:
                    System.out.print("Enter Roll No to Search: ");
                    Student s = sm.searchStudent(sc.nextInt());
                    sc.nextLine();
                    if (s != null)
                        s.displayInfo(true);
                    else
                        System.out.println("⚠ Student Not Found!");
                    break;

                case 5:
                    sm.viewAllStudents();
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("⚠ Invalid Choice! Try Again.");
            }
        }
    }
}
