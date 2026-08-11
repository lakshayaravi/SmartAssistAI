import java.util.Random;

public class JokeProvider {

    static String[] jokes = {

        "Why do programmers hate nature? Too many bugs 😂",

        "Why did Java developer wear glasses? Because they couldn't C# 😆",

        "AI will never replace humans... unless WiFi is strong 🤖"
    };

    public static String getJoke() {

        Random random = new Random();

        return jokes[random.nextInt(jokes.length)];
    }
}