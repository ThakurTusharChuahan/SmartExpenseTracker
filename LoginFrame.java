import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField username;
    JPasswordField password;

    JButton loginBtn;
    JButton registerBtn;

    public LoginFrame() {

        setTitle("Smart Finance Manager");
        setSize(450,250);

        setDefaultCloseOperation(
                EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                4,2,10,10));

        panel.add(new JLabel("Username"));

        username =
                new JTextField();

        panel.add(username);

        panel.add(new JLabel("Password"));

        password =
                new JPasswordField();

        panel.add(password);

        loginBtn =
                new JButton("Login");

        registerBtn =
                new JButton("Register");

        panel.add(loginBtn);
        panel.add(registerBtn);

        add(panel);

        loginBtn.addActionListener(e -> {

            String user =
                    username.getText();

            String pass =
                    new String(
                            password
                                    .getPassword());

           if(UserManager.validateUser(
        user,
        pass)) {

    UserSession.setCurrentUser(
            user);

    dispose();

    new DashboardFrame();
} else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Login");
            }
        });

        registerBtn.addActionListener(e -> {

            new RegisterFrame();
        });

        setVisible(true);
    }
}