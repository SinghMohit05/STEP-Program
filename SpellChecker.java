import java.util.*;

public class SpellChecker {
    // Method to split sentence into words without using split()
    public static String[] extractWords(String sentence) {
        List<String> words = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            if (c == ' ' || c == '.' || c == ',' || c == '!' || c == '?') {
                if (i > start) {
                    words.add(sentence.substring(start, i));
                }
                start = i + 1;
            }
        }
        if (start < sentence.length()) {
            words.add(sentence.substring(start));
        }
        return words.toArray(new String[0]);
    }

    // Method to calculate string distance (edit-like distance)
    public static int stringDistance(String a, String b) {
        int len1 = a.length();
        int len2 = b.length();
        int[][] dp = new int[len1 + 1][len2 + 1];

        for (int i = 0; i <= len1; i++) dp[i][0] = i;
        for (int j = 0; j <= len2; j++) dp[0][j] = j;

        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                 Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }
        return dp[len1][len2];
    }

    // Method to find closest dictionary word
    public static String suggestWord(String word, String[] dictionary) {
        String suggestion = word;
        int minDist = Integer.MAX_VALUE;
        for (String dictWord : dictionary) {
            int dist = stringDistance(word, dictWord);
            if (dist < minDist) {
                minDist = dist;
                suggestion = dictWord;
            }
        }
        return (minDist <= 2) ? suggestion : word;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dictionary = {"hello", "world", "java", "programming", "string", "checker"};

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        String[] words = extractWords(sentence);
        System.out.println("\nSpell Check Report:");
        System.out.printf("%-15s %-15s %-10s %-10s\n", "Word", "Suggestion", "Distance", "Status");

        for (String w : words) {
            String suggestion = suggestWord(w.toLowerCase(), dictionary);
            int dist = stringDistance(w.toLowerCase(), suggestion.toLowerCase());
            String status = (dist == 0) ? "Correct" : "Misspelled";
            System.out.printf("%-15s %-15s %-10d %-10s\n", w, suggestion, dist, status);
        }
        sc.close();
    }
}
