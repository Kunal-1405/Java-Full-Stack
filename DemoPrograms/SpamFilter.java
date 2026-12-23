
import java.util.*;

public class SpamFilter {

    static HashSet<String> spamWords = new HashSet<>(Arrays.asList(
            "otp", "password", "verify", "login", "account",
            "loan", "cash", "refund", "payment", "bank",
            "winner", "prize", "lottery", "jackpot", "reward",
            "free", "offer", "discount", "sale", "bonus",
            "urgent", "immediately", "suspended", "blocked", "expired"
    ));

    public static String checkSpam(String message) {

        message = message.toLowerCase();

        for (String word : spamWords) {
            if (message.contains(word)) {
                return word;
            }
        }
        return null;
    }

    public static void processMessages(Scanner sc) {

        int spamCount = 0;
        ArrayList<String> spamMessages = new ArrayList<>();

        System.out.print("Enter number of messages: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String message = sc.nextLine();
            String result = checkSpam(message);

            if (result != null) {
                spamCount++;
                spamMessages.add(message);
                System.out.println("SPAM MESSAGE");
            } else {
                System.out.println("NOT SPAM");
            }
        }

        System.out.println("\nTotal Spam Messages: " + spamCount);
        System.out.println("\nSpam Messages:");

        for (String message : spamMessages) {
            System.out.println(message);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        processMessages(sc);

        sc.close();
    }
}
