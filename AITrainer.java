import java.io.FileWriter;
import java.io.IOException;

public class AITrainer {

    public static void trainAI(String question, String answer) {

        try {

            FileWriter writer =
                new FileWriter("responses.txt", true);

            writer.write(question + "=" + answer + "\n");

            writer.close();

            System.out.println("AI trained successfully!");

        } catch(IOException e) {

            System.out.println("Training failed.");
        }
    }
}