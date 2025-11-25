import java.util.*;


abstract class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo();
}

class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    public Student(String name, String email, int rollNo, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public int getRollNo() { return rollNo; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade();
    }

    public void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else grade = 'D';
    }

    public void inputDetails(Scanner sc) {
        System.out.print("Enter Name: ");
        this.name = sc.nextLine();
        System.out.print("Enter Email: ");
        this.email = sc.nextLine();
        System.out.print("Enter Course: ");
        this.course = sc.nextLine();
        System.out.print("Enter Marks: ");
        this.marks = sc.nextDouble();
        sc.nextLine();
        calculateGrade();
    }

    @Override
    public void displayInfo() {
        System.out.println("Roll No: " + rollNo +
                " | Name: " + name +
                " | Email: " + email +
                " | Course: " + course +
                " | Marks: " + marks +
                " | Grade: " + grade);
    }

    public void displayDetails() {
        displayInfo();
    }
}


interface RecordActions {
    void addStudent(Student s);
    void deleteStudent(int roll);
    void updateStudent(int roll, double newMarks);
    void searchStudent(int roll);
    void viewAllStudents();
}

class Loader implements Runnable {
    @Override
    public void run() {
        System.out.print("Processing");
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(300);
                System.out.print(".");
            } catch (InterruptedException e) {
                System.out.println("Interrupted!");
            }
        }
        System.out.println("\nDone!");
    }
}

class StudentManager implements RecordActions {

    private List<Student> studentList = new ArrayList<>();
    private Map<Integer, Student> studentMap = new HashMap<>();

    @Override
    public void addStudent(Student s) {
        studentList.add(s);
        studentMap.put(s.getRollNo(), s);
        System.out.println("Student Added Successfully!");
    }

    @Override
    public void deleteStudent(int roll) {
        if (studentMap.containsKey(roll)) {
            Student s = studentMap.remove(roll);
            studentList.remove(s);
            System.out.println("Student Deleted!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    @Override
    public void updateStudent(int roll, double newMarks) {
        if (studentMap.containsKey(roll)) {
            studentMap.get(roll).setMarks(newMarks);
            System.out.println("Marks Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    @Override
    public void searchStudent(int roll) {
        if (studentMap.containsKey(roll)) {
            studentMap.get(roll).displayDetails();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    @Override
    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No Records Available!");
            return;
        }

        System.out.println("\n----- Student Records -----");
        for (Student s : studentList) {
            s.displayDetails();
        }
    }
}


public class StudentSystem {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== STUDENT RECORD MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Marks");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            Thread t = new Thread(new Loader());
            t.start();
            t.join();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    manager.addStudent(new Student(name, email, roll, course, marks));
                    break;

                case 2:
                    System.out.print("Enter Roll No to Delete: ");
                    manager.deleteStudent(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Roll No to Update: ");
                    int r = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double m = sc.nextDouble();
                    manager.updateStudent(r, m);
                    break;

                case 4:
                    System.out.print("Enter Roll No to Search: ");
                    manager.searchStudent(sc.nextInt());
                    break;

                case 5:
                    manager.viewAllStudents();
                    break;

                case 6:
                    System.out.println("Exiting System...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
