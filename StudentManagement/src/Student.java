
    public class Student {
    private int rollNo;
    private String name;
    private String course;
    private double marks;

    // 🔹 Constructor
    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // 🔹 Default constructor (useful for JDBC reads)
    public Student() {}

    // 🔹 Getters and Setters
    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // 🔹 To print easily
    @Override
    public String toString() {
        return "Student [RollNo=" + rollNo + ", Name=" + name + ", Course=" + course + ", Marks=" + marks + "]";
    }
}



