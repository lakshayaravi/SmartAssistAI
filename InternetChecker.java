import java.net.InetAddress;

public class InternetChecker {

    public static boolean isInternetAvailable() {

        try {

            InetAddress address =
                InetAddress.getByName("google.com");

            return address.isReachable(3000);

        } catch(Exception e) {

            return false;
        }
    }
}