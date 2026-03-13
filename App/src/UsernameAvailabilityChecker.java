import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class UsernameAvailabilityChecker {

    // username -> userId
    private ConcurrentHashMap<String, Integer> usernameMap;

    // username -> attempt count
    private ConcurrentHashMap<String, Integer> attemptFrequency;

    public UsernameAvailabilityChecker() {
        usernameMap = new ConcurrentHashMap<>();
        attemptFrequency = new ConcurrentHashMap<>();
    }

    // Check if username is available
    public boolean checkAvailability(String username) {

        // Track attempt frequency
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameMap.containsKey(username);
    }

    // Register username
    public boolean registerUsername(String username, int userId) {

        if (usernameMap.containsKey(username)) {
            return false;
        }

        usernameMap.put(username, userId);
        return true;
    }

    // Suggest alternative usernames
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;

            if (!usernameMap.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        String dotVersion = username.replace("_", ".");
        if (!usernameMap.containsKey(dotVersion)) {
            suggestions.add(dotVersion);
        }

        return suggestions;
    }

    // Get most attempted username
    public String getMostAttempted() {

        String mostAttempted = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        UsernameAvailabilityChecker service = new UsernameAvailabilityChecker();

        // Register existing users
        service.registerUsername("john_doe", 101);
        service.registerUsername("alice", 102);

        // Check availability
        System.out.println("Check john_doe: " +
                service.checkAvailability("john_doe"));

        System.out.println("Check jane_smith: " +
                service.checkAvailability("jane_smith"));

        // Suggestions
        System.out.println("Suggestions for john_doe: " +
                service.suggestAlternatives("john_doe"));

        // Simulate attempts
        for (int i = 0; i < 10543; i++) {
            service.checkAvailability("admin");
        }

        // Most attempted username
        System.out.println("Most Attempted Username: " +
                service.getMostAttempted());
    }
}