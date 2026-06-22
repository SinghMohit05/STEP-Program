import java.util.*;

public class TextCompressor {
    public static Map<Character, Integer> countFrequency(String text) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    public static Map<Character, String> buildCodes(Map<Character, Integer> freq) {
        Map<Character, String> codes = new LinkedHashMap<>();
        int codeNum = 1;
        for (char c : freq.keySet()) {
            codes.put(c, Integer.toString(codeNum++, 36)); // base36 code
        }
        return codes;
    }

    public static String compress(String text, Map<Character, String> codes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append(codes.get(text.charAt(i)));
        }
        return sb.toString();
    }

    public static String decompress(String compressed, Map<Character, String> codes) {
        Map<String, Character> reverse = new HashMap<>();
        for (Map.Entry<Character, String> e : codes.entrySet()) {
            reverse.put(e.getValue(), e.getKey());
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < compressed.length(); i++) {
            String code = String.valueOf(compressed.charAt(i));
            if (reverse.containsKey(code)) {
                result.append(reverse.get(code));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text to compress:");
        String text = sc.nextLine();

        Map<Character, Integer> freq = countFrequency(text);
        Map<Character, String> codes = buildCodes(freq);

        String compressed = compress(text, codes);
        String decompressed = decompress(compressed, codes);

        System.out.println("\nFrequency Table:");
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }

        System.out.println("\nCodes:");
        for (Map.Entry<Character, String> e : codes.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        System.out.println("\nOriginal: " + text);
        System.out.println("Compressed: " + compressed);
        System.out.println("Decompressed: " + decompressed);
        sc.close();
    }
}
