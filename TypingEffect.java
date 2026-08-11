public class TypingEffect {

    public static void showTyping() {

        System.out.println("Bot is typing...");
        
        try {
            Thread.sleep(1000);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}