import java.util.Random;

public class SmartReplyGenerator {

    static String[] replies = {

        "Interesting question 🤔",
        "Can you explain more?",
        "That sounds exciting!",
        "I understand what you mean.",
        "AI is learning continuously 🚀"
    };

    public static String randomReply() {

        Random random = new Random();

        return replies[random.nextInt(replies.length)];
    }
}