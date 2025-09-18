package dsa.string;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class WordReversal {

    public static String reverseWords(String s) {
        String trimmed = s.replaceAll("\\s+", " ").trim();

        String[] words = trimmed.split(" ");
        int len = words.length - 1;

        for (int i = 0; i <= len / 2; i++) {
            String left = words[i];
            String right = words[len - i];

            words[i] = right;
            words[len - i] = left;
        }

        return String.join(" ", words);
    }
}
