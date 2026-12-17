package MonthlyChallenges.Year26.December;

public class LongestArithmeticSequenceAfterChangingAtMostOneElement {
    public static void main(String[] args) {
        LongestArithmeticSequenceAfterChangingAtMostOneElement solution = new LongestArithmeticSequenceAfterChangingAtMostOneElement();

        int[][] tests = {
                {9, 7, 5, 10, 1},
                {1, 2, 6, 7},
                {1, 3, 5, 7, 9},
                {1, 1, 3, 4},
                {1, 2, 1, 2},
                {79734, 13414, 52866, 11223, 46264, 42963},
                {45165, 45154, 42337, 45132, 45121, 45110}
        };
        int[] answers = {5, 3, 5, 4, 3, 4, 6};

        for (int i = 0; i < tests.length; i++) {
            int result = solution.longestArithmetic(tests[i]);
            System.out.println(answers[i] == result);
        }
    }

    /**
     * LeetCode #3872. Longest Arithmetic Sequence After Changing At Most One Element.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     * <p>
     * A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.
     *
     * @param nums - an array of integers. 1 <= nums[i] <= 100_000.
     * @return - the maximum length of the arithmetic subarray after replacing at most one element in nums with any integer.
     */
    public int longestArithmetic(int[] nums) {
        int[][] leftEnds = new int[nums.length][2]; // {diff, length}
        leftEnds[0][0] = 100_001;
        leftEnds[0][1] = 1;
        for (int i = 1; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            if (diff == leftEnds[i - 1][0]) {
                leftEnds[i][1] = leftEnds[i - 1][1] + 1;
            } else {
                leftEnds[i][1] = 2;
            }
            leftEnds[i][0] = diff;
        }
        int[][] rightEnds = new int[nums.length][2]; // {diff, length}
        rightEnds[rightEnds.length - 1][0] = 100_001;
        rightEnds[rightEnds.length - 1][1] = 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            int diff = nums[i] - nums[i + 1];
            if (diff == rightEnds[i + 1][0]) {
                rightEnds[i][1] = rightEnds[i + 1][1] + 1;
            } else {
                rightEnds[i][1] = 2;
            }
            rightEnds[i][0] = diff;
        }

        int result = 0;

        for (int i = 1; i < nums.length - 1; i++) {
            result = Math.max(result, Math.max(leftEnds[i][1], rightEnds[i][1]) + 1);
            if ((nums[i - 1] + leftEnds[i - 1][0] * 2) == nums[i + 1]) {
                int curRes;
                if (leftEnds[i - 1][0] == -1 * rightEnds[i + 1][0]) {
                    curRes = leftEnds[i - 1][1] + rightEnds[i + 1][1] + 1;
                } else {
                    curRes = leftEnds[i - 1][1] + 2;
                }
                result = Math.max(result, curRes);
            }
            if (nums[i - 1] == (nums[i + 1] + rightEnds[i + 1][0] * 2)) {
                int curRes;
                if (leftEnds[i - 1][0] == -1 * rightEnds[i + 1][0]) {
                    curRes = leftEnds[i - 1][1] + rightEnds[i + 1][1] + 1;
                } else {
                    curRes = rightEnds[i + 1][1] + 2;
                }
                result = Math.max(result, curRes);
            }
        }

        return result;
    }
}
