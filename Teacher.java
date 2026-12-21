public class Teacher extends Person {

    private String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String getExtra() {
        return "Subject: " + subject;
    }
}
