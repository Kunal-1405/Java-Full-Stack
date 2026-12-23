
import java.util.*;

public class FeedbackAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> positive = new HashSet<>(Arrays.asList(
                "good", "great", "excellent", "amazing",
                "happy", "satisfied", "helpful", "friendly",
                "wonderful", "recommend"
        ));

        HashSet<String> negative = new HashSet<>(Arrays.asList(
                "bad", "poor", "terrible", "worst",
                "disappointed", "rude", "useless", "horrible",
                "slow", "expensive"
        ));

        while (sc.hasNextLine()) {
            String feedback = sc.nextLine().toLowerCase();

            boolean isPositive = false;
            boolean isNegative = false;

            for (String word : positive) {
                if (feedback.contains(word)) {
                    isPositive = true;
                    break;
                }
            }

            for (String word : negative) {
                if (feedback.contains(word)) {
                    isNegative = true;
                    break;
                }
            }

            if (isPositive && !isNegative)
                System.out.println("POSITIVE FEEDBACK");
            else if (isNegative && !isPositive)
                System.out.println("NEGATIVE FEEDBACK");
        }

        sc.close();
    }
}
