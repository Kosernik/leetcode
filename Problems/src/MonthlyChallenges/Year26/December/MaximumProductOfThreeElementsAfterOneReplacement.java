package MonthlyChallenges.Year26.December;

public class MaximumProductOfThreeElementsAfterOneReplacement {

    /**
     * LeetCode №3732. Maximum Product of Three Elements After One Replacement.
     * <p>
     * Complexity - O(N)
     * Memory - O(1)
     *
     * @param nums - an array of integers.
     * @return - an integer denoting the maximum product of any three elements at distinct indices after replacing
     * exactly one element in the array with any integer value in the range [-105, 105] (inclusive).
     */
    public long maxProduct(int[] nums) {
        long maxVal = 100_000;
        int[] minAndMax = new int[4];
        minAndMax[0] = Integer.MAX_VALUE;
        minAndMax[1] = Integer.MAX_VALUE;
        minAndMax[2] = Integer.MIN_VALUE;
        minAndMax[3] = Integer.MIN_VALUE;

        for (int number : nums) {
            updateMinMax(number, minAndMax);
        }

        long negatives = maxVal * minAndMax[0] * minAndMax[1];
        long positives = maxVal * minAndMax[2] * minAndMax[3];
        long mix = maxVal * -1 * minAndMax[0] * minAndMax[3];

        return Math.max(Math.max(positives, negatives), mix);
    }

    private void updateMinMax(int number, int[] minAndMax) {
        if (number < minAndMax[0]) {
            minAndMax[1] = minAndMax[0];
            minAndMax[0] = number;
        } else if (number < minAndMax[1]) {
            minAndMax[1] = number;
        }

        if (number > minAndMax[3]) {
            minAndMax[2] = minAndMax[3];
            minAndMax[3] = number;
        } else if (number > minAndMax[2]) {
            minAndMax[2] = number;
        }
    }
}
