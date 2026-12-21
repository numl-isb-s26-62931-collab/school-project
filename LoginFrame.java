import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField userField = new JTextField(15);
    private JPasswordField passField = new JPasswordField(15);
    private JLabel message = new JLabel(" ", SwingConstants.CENTER);

    public LoginFrame() {
        setTitle("Login - " + Displayable.SCHOOL_NAME);
        setLayout(new BorderLayout());

        JLabel picture = new JLabel(new ImageIcon("logo.png"));
        add(picture, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));
        form.add(new JLabel("Username:"));
        form.add(userField);
        form.add(new JLabel("Password:"));
        form.add(passField);
        add(form, BorderLayout.CENTER);

        JButton loginBtn = new JButton("Login");
        JPanel bottom = new JPanel(new GridLayout(3, 1, 5, 5));
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 40, 15, 40));
        bottom.add(loginBtn);
        bottom.add(message);
        bottom.add(new JLabel("Demo login:  admin / 1234", SwingConstants.CENTER));
        add(bottom, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(loginBtn);
        loginBtn.addActionListener(e -> checkLogin());

        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void checkLogin() {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {
            new MainFrame().setVisible(true);
            dispose();
        } else {
            message.setForeground(Color.RED);
            message.setText("Wrong username or password!");
        }
    }
}
