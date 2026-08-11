import java.time.LocalTime;
import java.time.LocalDate;
import java.util.Map;

public class ChatEngine {

    private Map<String, String> faq;

    public ChatEngine() {

        faq = FAQTrainer.loadFAQs();
    }

    public String getResponse(String input) {

        input = input.toLowerCase();

        // Count Messages
        ChatStatistics.incrementMessages();

        // Save User Chat
        ResponseLogger.saveChat("User", input);

        // Mood Detection
        String moodReply = MoodDetector.detectMood(input);

        if(!moodReply.equals("")) {

            ResponseLogger.saveChat("Bot", moodReply);

            return moodReply;
        }

        // Greeting
        if(input.contains("hello")
                || input.contains("hi")) {

            String response =
                    "Hello! Nice to meet you 😊";

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Time
        else if(input.contains("time")) {

            String response =
                    "Current time is: "
                    + LocalTime.now().withNano(0);

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Date
        else if(input.contains("date")) {

            String response =
                    "Today's date is: "
                    + LocalDate.now();

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Bot Name
        else if(input.contains("your name")) {

            String response =
                    "I am SmartAssist AI Chatbot 🤖";

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // How are you
        else if(input.contains("how are you")) {

            String response =
                    "I'm functioning perfectly 🚀";

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Thanks
        else if(input.contains("thank")) {

            String response =
                    "You're welcome 😊";

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Joke Feature
        else if(input.contains("joke")) {

            String response =
                    JokeProvider.getJoke();

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Weather Feature
        else if(input.contains("weather")) {

            String response =
                    WeatherSimulator.getWeather();

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Password Generator
        else if(input.contains("password")) {

            String response =
                    "Generated Password: "
                    + PasswordGenerator.generatePassword();

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Internet Checker
        else if(input.contains("internet")) {

            String response;

            if(InternetChecker.isInternetAvailable()) {

                response =
                        "Internet is connected 🌐";

            } else {

                response =
                        "No internet connection.";
            }

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Calculator Feature
        else if(input.contains("calculate")) {

            String response =
                    "Calculator Feature Ready 🔢";

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // Total Messages
        else if(input.contains("messages")) {

            String response =
                    "Total messages processed: "
                    + ChatStatistics.getTotalMessages();

            ResponseLogger.saveChat("Bot", response);

            return response;
        }

        // FAQ Responses
        for(String key : faq.keySet()) {

            if(input.contains(key)) {

                String response = faq.get(key);

                ResponseLogger.saveChat("Bot", response);

                return response;
            }
        }

        // Smart Random Reply
        String randomReply =
                SmartReplyGenerator.randomReply();

        ResponseLogger.saveChat("Bot", randomReply);

        return randomReply;
    }
}