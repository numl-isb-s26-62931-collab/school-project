import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private School school = new School();

    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"Student", "Teacher"});
    private JTextField nameField = new JTextField(10);
    private JTextField ageField = new JTextField(10);
    private JLabel extraLabel = new JLabel("Marks:");
    private JTextField extraField = new JTextField(10);

    private DefaultTableModel model =
            new DefaultTableModel(new String[]{"ID", "Role", "Name", "Age", "Details"}, 0);
    private JTable table = new JTable(model);

    private JTextField searchField = new JTextField(10);
    private JLabel stats = new JLabel("No records yet");

    public MainFrame() {
        setTitle(Displayable.SCHOOL_NAME + " - Dashboard");
        setLayout(new BorderLayout(5, 5));

        add(makeHeader(), BorderLayout.NORTH);
        add(makeForm(), BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(makeBottom(), BorderLayout.SOUTH);

        table.setDefaultEditor(Object.class, null);

        setSize(850, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private JPanel makeHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 80, 160));
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel(Displayable.SCHOOL_NAME + " - Record System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        header.add(title, BorderLayout.WEST);
        header.add(logout, BorderLayout.EAST);
        return header;
    }

    private JPanel makeForm() {
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Add Record"));

        form.add(new JLabel("Type:"));   form.add(typeBox);
        form.add(new JLabel("Name:"));   form.add(nameField);
        form.add(new JLabel("Age:"));    form.add(ageField);
        form.add(extraLabel);            form.add(extraField);

        JButton addBtn = new JButton("Add");
        form.add(new JLabel(""));
        form.add(addBtn);

        typeBox.addActionListener(e -> {
            if (typeBox.getSelectedItem().equals("Student")) {
                extraLabel.setText("Marks:");
            } else {
                extraLabel.setText("Subject:");
            }
        });
        addBtn.addActionListener(e -> addPerson());
        return form;
    }

    private JPanel makeBottom() {
        JPanel bottom = new JPanel(new FlowLayout());

        JButton searchBtn = new JButton("Search");
        JButton showBtn = new JButton("Show All");
        JButton deleteBtn = new JButton("Delete Selected");

        bottom.add(new JLabel("Name:"));
        bottom.add(searchField);
        bottom.add(searchBtn);
        bottom.add(showBtn);
        bottom.add(deleteBtn);
        bottom.add(stats);

        searchBtn.addActionListener(e -> showInTable(school.search(searchField.getText().trim())));
        showBtn.addActionListener(e -> showInTable(school.getAll()));
        deleteBtn.addActionListener(e -> deleteSelected());
        return bottom;
    }

    private void addPerson() {
        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String extra = extraField.getText().trim();

            if (name.isEmpty() || extra.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            if (typeBox.getSelectedItem().equals("Student")) {
                school.add(new Student(name, age, Integer.parseInt(extra)));
            } else {
                school.add(new Teacher(name, age, extra));
            }

            nameField.setText("");
            ageField.setText("");
            extraField.setText("");
            showInTable(school.getAll());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age (and Marks) must be numbers.");
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        school.deleteById(id);
        showInTable(school.getAll());
    }

    private void showInTable(ArrayList<Person> list) {
        model.setRowCount(0);
        for (Person p : list) {
            model.addRow(new Object[]{p.getId(), p.getRole(), p.getName(), p.getAge(), p.getExtra()});
        }
        stats.setText("Students: " + school.countStudents()
                + "  Teachers: " + school.countTeachers()
                + "  Avg marks: " + String.format("%.1f", school.averageMarks()));
    }
}
