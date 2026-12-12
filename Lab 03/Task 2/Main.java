import java.util.ArrayList;

// package university.model;
class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks. Old value kept.");
        }
    }
}

// package university.model;
class Course {
    private String courseName;
    private ArrayList<Student> students;

    public Course(String courseName) {
        this.courseName = courseName;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void printRoster() {
        System.out.println("Course: " + courseName);
        for (Student s : students) {
            System.out.println(s.getName() + ": " + s.getMarks());
        }
    }

    public double getAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Student s : students) {
            sum = sum + s.getMarks();
        }
        return sum / students.size();
    }

    public Student getTopStudent() {
        if (students.isEmpty()) {
            return null;
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getMarks() > top.getMarks()) {
                top = s;
            }
        }
        return top;
    }
}

// package university.main;
public class Main {
    public static void main(String[] args) {
        Course course = new Course("OOP II");

        Student rafi = new Student("Rafi", 85);
        Student mitu = new Student("Mitu", 72);
        Student nila = new Student("Nila", 91);

        course.addStudent(rafi);
        course.addStudent(mitu);
        course.addStudent(nila);

        course.printRoster();
        System.out.println("Average: " + String.format("%.2f", course.getAverage()));
        System.out.println("Top student: " + course.getTopStudent().getName());

        rafi.setMarks(-5);
        System.out.println("Rafi still has " + rafi.getMarks());
    }
}
