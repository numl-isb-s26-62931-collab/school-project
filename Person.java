public abstract class Person implements Displayable {

    private static int count = 0;

    protected int id;
    private String name;
    private int age;

    public Person(String name, int age) {
        count++;
        this.id = count;
        this.name = name;
        setAge(age);
    }

    public abstract String getRole();
    public abstract String getExtra();

    public final int getId() {
        return id;
    }

    public String getName() { return name; }
    public int getAge()     { return age; }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            this.age = 1;
        }
    }

    @Override
    public String getDetails() {
        return getRole() + " #" + id + " | " + name + " | Age " + age + " | " + getExtra();
    }
}
