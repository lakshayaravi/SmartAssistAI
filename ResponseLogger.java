import java.io.FileWriter;
import java.io.IOException;

public class ResponseLogger {

    public static void saveChat(String sender, String message) {

        try {

            FileWriter writer = new FileWriter("chat_history.txt", true);

            writer.write(sender + ": " + message + "\n");

            writer.close();

        } catch(IOException e) {

            System.out.println("Error saving chat.");
        }
    }
}