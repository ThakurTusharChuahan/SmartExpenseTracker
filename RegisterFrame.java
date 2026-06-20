import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Register");
        setSize(400,250);
        setLocationRelativeTo(null);

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                3,2,10,10));

        JTextField username =
                new JTextField();

        JPasswordField password =
                new JPasswordField();

        JButton registerBtn =
                new JButton("Register");

        panel.add(new JLabel("Username"));
        panel.add(username);

        panel.add(new JLabel("Password"));
        panel.add(password);

        panel.add(new JLabel(""));
        panel.add(registerBtn);

        add(panel);

        registerBtn.addActionListener(e -> {

            String user =
                    username.getText();

            String pass =
                    new String(
                            password
                                    .getPassword());

            if(UserManager.registerUser(
                    user,
                    pass)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful");

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Failed");
            }
        });

        setVisible(true);
    }
}