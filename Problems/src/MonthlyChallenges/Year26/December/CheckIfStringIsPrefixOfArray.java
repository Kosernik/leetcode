package MonthlyChallenges.Year26.December;

public class CheckIfStringIsPrefixOfArray {

    /**
     * LeetCode №1961. Check If String Is a Prefix of Array.
     * <p>
     * Complexity - O(N), N = s.length.
     * Memory - O(1)
     * <p>
     * A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some
     * positive k no larger than words.length.
     *
     * @param s     - a string.
     * @param words - an array of strings.
     * @return - true if s is a prefix string of words, or false otherwise.
     */
    public boolean isPrefixString(String s, String[] words) {
        int sIdx = 0;
        int wordIdx = 0, charIdx = 0;

        while (sIdx < s.length()) {
            if (charIdx == words[wordIdx].length()) {
                wordIdx++;
                if (wordIdx == words.length) return false;
                charIdx = 0;
            }

            if (s.charAt(sIdx) != words[wordIdx].charAt(charIdx)) return false;

            sIdx++;
            charIdx++;
        }

        return charIdx == words[wordIdx].length();
    }
}
