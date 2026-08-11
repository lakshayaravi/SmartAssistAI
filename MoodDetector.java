public class MoodDetector {

    public static String detectMood(String input) {

        input = input.toLowerCase();

        if(input.contains("sad") || input.contains("upset")) {
            return "I am sorry to hear that 😔";
        }

        else if(input.contains("happy") || input.contains("great")) {
            return "That's wonderful 😊";
        }

        else if(input.contains("angry")) {
            return "Please stay calm. I am here to help.";
        }

        return "";
    }
}