import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        // Krijo një instancë të UserManager që do të ndahet midis login-it dhe regjistrimit
        UserManager userManager = new UserManager();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame(userManager).setVisible(true);
            }
        });
    }
}
