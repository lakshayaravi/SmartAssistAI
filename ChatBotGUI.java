import javax.swing.*;
import java.awt.*;

public class ChatBotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private ChatEngine engine;

    public ChatBotGUI() {

        engine = new ChatEngine();

        setTitle("SmartAssist AI Chatbot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setBackground(Color.BLACK);
        chatArea.setForeground(Color.GREEN);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        chatArea.append("🤖 SmartAssist AI: Hello! Ask me anything.\n");

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        setVisible(true);
    }

    private void sendMessage() {

        String userInput = inputField.getText();

        if(userInput.trim().isEmpty()) {
            return;
        }

        chatArea.append("👤 You: " + userInput + "\n");

        String response = engine.getResponse(userInput);

        chatArea.append("🤖 Bot: " + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {
        new ChatBotGUI();
    }
}