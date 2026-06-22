import java.util.*;

public class PasswordAnalyzer {
    // Analyze password strength
    public static int analyzePassword(String password) {
        int upper = 0, lower = 0, digit = 0, special = 0;

        for (char c : password.toCharArray()) {
            if (c >= 65 && c <= 90) upper++;
            else if (c >= 97 && c <= 122) lower++;
            else if (c >= 48 && c <= 57) digit++;
            else special++;
        }

        int score = 0;
        if (password.length() > 8) score += (password.length() - 8) * 2;
        if (upper > 0) score += 10;
        if (lower > 0) score += 10;
        if (digit > 0) score += 10;
        if (special > 0) score += 10;

        // Deduct for common patterns
        if (password.toLowerCase().contains("123") || 
            password.toLowerCase().contains("abc") || 
            password.toLowerCase().contains("qwerty")) {
            score -= 10;
        }

        return Math.max(score, 0);
    }

    public static String strengthLevel(int score) {
        if (score <= 20) return "Weak";
        else if (score <= 50) return "Medium";
        else return "Strong";
    }

    // Generate strong password
    public static String generatePassword(int length) {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()_+-=[]{};:,.<>?";

        String all = upper + lower + digits + special;
        StringBuilder sb = new StringBuilder();

        Random rand = new Random();
        sb.append(upper.charAt(rand.nextInt(upper.length())));
        sb.append(lower.charAt(rand.nextInt(lower.length())));
        sb.append(digits.charAt(rand.nextInt(digits.length())));
        sb.append(special.charAt(rand.nextInt(special.length())));

        while (sb.length() < length) {
            sb.append(all.charAt(rand.nextInt(all.length())));
        }

        // Shuffle
        List<Character> chars = new ArrayList<>();
        for (char c : sb.toString().toCharArray()) chars.add(c);
        Collections.shuffle(chars);
        StringBuilder finalPass = new StringBuilder();
        for (char c : chars) finalPass.append(c);

        return finalPass.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter passwords (comma separated):");
        String[] passwords = sc.nextLine().split(",");

        System.out.printf("%-20s %-10s %-10s\n", "Password", "Score", "Strength");
        for (String pass : passwords) {
            pass = pass.trim();
            int score = analyzePassword(pass);
            System.out.printf("%-20s %-10d %-10s\n", pass, score, strengthLevel(score));
        }

        System.out.println("\nGenerated Strong Password: " + generatePassword(12));
        sc.close();
    }
}
