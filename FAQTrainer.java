import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FAQTrainer {

    public static Map<String, String> loadFAQs() {

        Map<String, String> faqMap = new HashMap<>();

        try {

            BufferedReader br = new BufferedReader(new FileReader("responses.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] parts = line.split("=");

                if(parts.length == 2) {

                    faqMap.put(parts[0].toLowerCase(), parts[1]);
                }
            }

            br.close();

        } catch(Exception e) {

            System.out.println("FAQ file not found.");
        }

        return faqMap;
    }
}