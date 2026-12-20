package MonthlyChallenges.Year26.December;

public class SumOfSubarrayRanges {

    /**
     * LeetCode №2104. Sum of Subarray Ranges.
     * <p>
     * Complexity - O(N^2)
     * Memory - O(1)
     * <p>
     * The range of a subarray of nums is the difference between the largest and smallest element in the subarray.
     *
     * @param nums - an array of integers.
     * @return - the sum of all subarray ranges of nums.
     */
    public long subArrayRanges(int[] nums) {
        long result = 0;

        for (int left = 0; left < nums.length; left++) {
            int min = nums[left];
            int max = nums[left];

            for (int right = left; right < nums.length; right++) {
                min = Math.min(min, nums[right]);
                max = Math.max(max, nums[right]);

                result += max - min;
            }
        }

        return result;
    }
}
