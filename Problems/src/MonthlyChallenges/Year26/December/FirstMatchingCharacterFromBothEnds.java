package MonthlyChallenges.Year26.December;

public class FirstMatchingCharacterFromBothEnds {

    /**
     * LeetCode №3884. First Matching Character From Both Ends.
     * <p>
     * Complexity - O(N)
     * Memory - O(1)
     *
     * @param s - a string.
     * @return - the smallest index i such that s.charAt(i) == s.charAt(n - i - 1). If no such index exists, returns -1.
     */
    public int firstMatchingIndex(String s) {
        for (int left = 0, right = s.length() - 1; left <= right; left++, right--) {
            if (s.charAt(left) == s.charAt(right)) return left;
        }
        return -1;
    }
}
