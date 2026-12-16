package MonthlyChallenges.Year26.December;

public class LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement {
    public static void main(String[] args) {
        LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement solution = new LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement();

        int[][] tests = {
                {1, 2, 3, 1, 2},
                {2, 2, 2, 2, 2},
                {1, 2, 4, 3, 5, 6},
                {1, 2, 4, 3, 2, 5, 6},
                {8, 7, 6, 5, 1, 2, 3},
                {1, 2, 3, 1, 0, 0, 0},
                {9, 7, 6, 4, 3, 1}
        };

        int[] answers = {
                4, 5, 6, 4, 4, 4, 2
        };

        for (int i = 0; i < tests.length; i++) {
            int result = solution.longestSubarray(tests[i]);
            System.out.println(answers[i] == result);
        }
    }

    /**
     * LeetCode №3738. Longest Non-Decreasing Subarray After Replacing at Most One Element.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     *
     * @param nums - an array of integers.
     * @return - the length of the longest non-decreasing subarray that can be obtained after performing at most one
     * replacement of an element in the array with any integer value.
     */
    public int longestSubarray(int[] nums) {
        int result = 1;

        //  prefix[i][0] - end index of subarray
        //  prefix[i][1] - start index of subarray
        int[][] prefix = new int[nums.length][2];
        for (int i = 0; i < prefix.length; i++) {
            prefix[i] = new int[]{i, i};
        }
        prefix[0][0] = 0;
        prefix[0][1] = 0;

        int start = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] >= nums[i - 1]) {
                prefix[start][0] = i;
                prefix[i][1] = start;
                result = Math.max(result, i - start + 1);
            } else {
                start = i;
                prefix[start][0] = i;
                prefix[i][1] = i;
            }
        }
        if (result == nums.length) return result;

        //  *#####
        //  *****#####
        for (int i = 1; i < nums.length; i++) {
            if ((i - 2) >= 0 && nums[i - 2] <= nums[i]) {
                result = Math.max(result, prefix[i][0] - prefix[i - 1][1] + 1);
            }
            if ((i + 1) < nums.length && nums[i + 1] >= nums[i - 1]) {
                result = Math.max(result, prefix[i][0] - prefix[i - 1][1] + 1);
            }
            result = Math.max(result, prefix[i][0] - prefix[i][1] + 2);
        }

        //  *****&######
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                result = Math.max(result, (prefix[i + 1][0] - i) + (i - prefix[i - 1][1]) + 1);
            }
        }

        return result;
    }
}
