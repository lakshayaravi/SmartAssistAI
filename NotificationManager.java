import javax.swing.JOptionPane;

public class NotificationManager {

    public static void showNotification(String message) {

        JOptionPane.showMessageDialog(
            null,
            message,
            "SmartAssist Notification",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}