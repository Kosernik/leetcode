package MonthlyChallenges.Year26.December;

import java.util.HashMap;
import java.util.Map;

public class ReplaceElementsInArray {

    /**
     * LeetCode №2295. Replace Elements in an Array.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     *
     * @param nums       - an array of distinct integers.
     * @param operations - an array of operations, where in the i-th operation you replace the number
     *                   operations[i][0] with operations[i][1].
     *                   It is guaranteed that in the ith operation:
     *                   operations[i][0] exists in nums;
     *                   operations[i][1] does not exist in nums.
     * @return - the array obtained after applying all the operations.
     */
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indices = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            indices.put(nums[i], i);
        }

        for (var operation : operations) {
            int old = operation[0], updated = operation[1];
            indices.put(updated, indices.get(old));
            indices.remove(old);
        }

        int[] result = new int[nums.length];

        for (var entry : indices.entrySet()) {
            result[entry.getValue()] = entry.getKey();
        }

        return result;
    }
}
