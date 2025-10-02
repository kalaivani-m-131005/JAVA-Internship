import java.util.*;

public class Recommendation {
    public static void main(String[] args) {
        // Step 1: Example dataset (Users & what they like)
        Map<String, List<String>> userPrefs = new HashMap<>();
        userPrefs.put("User1", Arrays.asList("Java", "Python", "C++"));
        userPrefs.put("User2", Arrays.asList("Java", "Python"));
        userPrefs.put("User3", Arrays.asList("Python", "C"));
        userPrefs.put("User4", Arrays.asList("JavaScript", "Python", "C++"));

        // Step 2: Target user we want recommendations for
        String targetUser = "User2";
        System.out.println("🔍 Recommendations for " + targetUser + ":");

        // Step 3: Collect recommendations
        Set<String> recommendations = new HashSet<>();
        for (Map.Entry<String, List<String>> entry : userPrefs.entrySet()) {
            if (!entry.getKey().equals(targetUser)) {
                for (String item : entry.getValue()) {
                    if (!userPrefs.get(targetUser).contains(item)) {
                        recommendations.add(item);
                    }
                }
            }
        }

        // Step 4: Show recommendations
        if (recommendations.isEmpty()) {
            System.out.println("No new recommendations found.");
        } else {
            for (String rec : recommendations) {
                System.out.println("👉 Try learning: " + rec);
            }
        }
    }
}
