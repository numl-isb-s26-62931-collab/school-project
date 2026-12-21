public class Student extends Person {

    private int marks;

    public Student(String name, int age, int marks) {
        super(name, age);
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 80) {
            return "A";
        } else if (marks >= 60) {
            return "B";
        } else if (marks >= 40) {
            return "C";
        } else {
            return "Fail";
        }
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String getExtra() {
        return "Marks " + marks + " (Grade " + getGrade() + ")";
    }
}
