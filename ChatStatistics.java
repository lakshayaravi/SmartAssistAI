public class ChatStatistics {

    private static int totalMessages = 0;

    public static void incrementMessages() {

        totalMessages++;
    }

    public static int getTotalMessages() {

        return totalMessages;
    }
}