import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    public SplashScreen() {

        setTitle("Welcome");
        setSize(400, 200);

        JLabel label = new JLabel(
            "Welcome to SmartAssist AI",
            SwingConstants.CENTER
        );

        label.setFont(new Font("Arial", Font.BOLD, 22));

        add(label);

        setLocationRelativeTo(null);
        setVisible(true);

        try {
            Thread.sleep(2000);
        } catch(Exception e) {
            e.printStackTrace();
        }

        dispose();

        new ChatBotGUI();
    }

    public static void main(String[] args) {

        new SplashScreen();
    }
}