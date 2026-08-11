import javax.swing.JOptionPane;

public class UserAuthenticator {

    public static boolean login() {

        String username = JOptionPane.showInputDialog(
                "Enter Username");

        String password = JOptionPane.showInputDialog(
                "Enter Password");

        return username.equals("admin")
                && password.equals("1234");
    }
}