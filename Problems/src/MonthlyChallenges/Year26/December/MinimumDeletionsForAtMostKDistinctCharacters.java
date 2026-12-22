package MonthlyChallenges.Year26.December;

import java.util.Arrays;

public class MinimumDeletionsForAtMostKDistinctCharacters {

    /**
     * LeetCode №3545. Minimum Deletions for At Most K Distinct Characters.
     * <p>
     * Complexity - O(N)
     * Memory - O(1)
     *
     * @param s - a string of lowercase english letters.
     * @param k - the maximum number of distinct letters.
     * @return - the minimum number of deletions required to make s consist only of at most k distinct letters.
     */
    public int minDeletion(String s, int k) {
        int[] counts = new int[26];

        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }

        Arrays.sort(counts);
        int result = 0;

        for (int i = counts.length - 1; i >= 0; i--) {
            if (counts[i] > 0) {
                k--;
                if (k < 0) result += counts[i];
            }
        }

        return result;
    }
}
