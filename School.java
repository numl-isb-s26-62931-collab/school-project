import java.util.ArrayList;

public class School {

    private ArrayList<Person> people = new ArrayList<>();

    public void add(Person p) {
        people.add(p);
    }

    public ArrayList<Person> getAll() {
        return people;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).getId() == id) {
                people.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Person> search(String text) {
        ArrayList<Person> result = new ArrayList<>();
        for (Person p : people) {
            if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public int countStudents() {
        int c = 0;
        for (Person p : people) {
            if (p instanceof Student) {
                c++;
            }
        }
        return c;
    }

    public int countTeachers() {
        return people.size() - countStudents();
    }

    public double averageMarks() {
        int total = 0, c = 0;
        for (Person p : people) {
            if (p instanceof Student) {
                total += ((Student) p).getMarks();
                c++;
            }
        }
        if (c == 0) {
            return 0;
        }
        return (double) total / c;
    }
}
