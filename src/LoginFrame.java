import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnRegister;
    private UserManager userManager;

    public LoginFrame(UserManager userManager) {
        this.userManager = userManager;
        setTitle("Login");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Krijimi i komponentëve të dritares
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");
        panel.add(btnLogin);
        panel.add(btnRegister);

        add(panel);

        // Veprimet për butonat
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openRegistration();
            }
        });
    }

    private void login() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        if (userManager.loginUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            // Pas login-it të suksesshëm, hapim dritaren kryesore të aplikacionit
            ShpenzimeFrame expenseGUI = new ShpenzimeFrame();
            expenseGUI.setVisible(true);
            dispose(); // Mbyll dritaren e loginit
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openRegistration() {
        ShpenzimeFrame regFrame = new ShpenzimeFrame();
        regFrame.setVisible(true);
    }
}
