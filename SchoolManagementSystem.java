import java.util.*;
import java.io.*;

// Student Class
class Student {
    int id;
    String name;
    int age;
    String department;
    double marks;

    Student(int id, String name, int age, String department, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("---------------------------");
    }
}

// Teacher Class
class Teacher {
    int id;
    String name;
    String subject;

    Teacher(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }

    void display() {
        System.out.println("Teacher ID: " + id);
        System.out.println("Teacher Name: " + name);
        System.out.println("Subject: " + subject);
        System.out.println("---------------------------");
    }
}

// Main Class
public class SchoolManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Teacher> teachers = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(id, name, age, dept, marks));

        System.out.println("Student Added Successfully!\n");
    }

    // View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Records Found.\n");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent() {
        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found.\n");
    }

    // Delete Student
    static void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();

            if (s.id == id) {
                iterator.remove();
                System.out.println("Student Deleted Successfully!\n");
                return;
            }
        }

        System.out.println("Student Not Found.\n");
    }

    // Add Teacher
    static void addTeacher() {
        System.out.print("Enter Teacher ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Teacher Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        teachers.add(new Teacher(id, name, subject));

        System.out.println("Teacher Added Successfully!\n");
    }

    // View Teachers
    static void viewTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No Teacher Records Found.\n");
            return;
        }

        for (Teacher t : teachers) {
            t.display();
        }
    }

    // Save Students to File
    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter("students.txt");

            for (Student s : students) {
                fw.write(
                    s.id + "," +
                    s.name + "," +
                    s.age + "," +
                    s.department + "," +
                    s.marks + "\n"
                );
            }

            fw.close();

            System.out.println("Student Records Saved Successfully!\n");

        } catch (IOException e) {
            System.out.println("Error Saving File.");
        }
    }

    // Main Menu
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Add Teacher");
            System.out.println("6. View Teachers");
            System.out.println("7. Save Student Records");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    addTeacher();
                    break;

                case 6:
                    viewTeachers();
                    break;

                case 7:
                    saveToFile();
                    break;

                case 8:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!\n");
            }

        } while (choice != 8);
    }
}