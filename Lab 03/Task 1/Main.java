class Student {
    private String name;
    private int id;
    private double marks;

    public Student(String name, int id, double marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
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

    public String getGrade() {
        if (marks >= 80) {
            return "A";
        } else if (marks >= 60) {
            return "B";
        } else {
            return "C";
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks + " | Grade: " + getGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Nabila", 101, 78.5);
        s.displayInfo();

        s.setMarks(92);
        s.displayInfo();

        s.setMarks(150);
        s.displayInfo();
    }
}
