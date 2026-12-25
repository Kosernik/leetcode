package MonthlyChallenges.Year26.December;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BulbSwitcherII {
    public static void main(String[] args) {
        BulbSwitcherII solution = new BulbSwitcherII();

        int[] testN = {1, 2, 3, 745, 1000, 1};
        int[] testPresses = {1, 1, 1, 820, 0, 0};
        int[] answers = {2, 3, 4, 8, 1, 1};
        for (int i = 0; i < testN.length; i++) {
            System.out.println(solution.flipLights(testN[i], testPresses[i]) == answers[i]);
        }
    }

    int[] operations;

    /**
     * LeetCode №672. Bulb Switcher II.
     * <p>
     * Types of buttons:
     * * Button 1: Flips the status of all the bulbs.
     * * Button 2: Flips the status of all the bulbs with even labels (i.e., 2, 4, ...).
     * * Button 3: Flips the status of all the bulbs with odd labels (i.e., 1, 3, ...).
     * * Button 4: Flips the status of all the bulbs with a label j = 3k + 1 where k = 0, 1, 2, ... (i.e., 1, 4, 7, ...).
     *
     * @param n       - the number of bulbs (1 indexed). 1 <= n <= 1000
     * @param presses - the exact number of presses. 0 <= presses <= 1000
     * @return - the number of different possible statuses after performing exactly 'presses' button presses.
     */
    public int flipLights(int n, int presses) {
        operations = new int[]{
                0b111111, // Flip all bulbs
                0b101010, // Flip bulbs at even places
                0b010101, // Flip bulbs at odd places
                0b001001  // Flip bulbs at 3k+1
        };

        int mask = (1 << Math.min(n, 7)) - 1;

        for (int i = 0; i < operations.length; i++) {
            operations[i] &= mask;
        }

        Set<Integer> uniques = new HashSet<>();
        helper(mask, Math.min(presses, 16), new HashMap<>(), uniques);
        return uniques.size();
    }

    private void helper(int bulbStatus, int presses, Map<Integer, Set<Integer>> computed, Set<Integer> uniqueStates) {
        if (presses == 0) {
            uniqueStates.add(bulbStatus);
            return;
        }
        if (computed.containsKey(bulbStatus) && computed.get(bulbStatus).contains(presses)) return;

        for (int operation : operations) {
            helper(bulbStatus ^ operation, presses - 1, computed, uniqueStates);
        }

        if (!computed.containsKey(bulbStatus)) {
            computed.put(bulbStatus, new HashSet<>());
        }
        computed.get(bulbStatus).add(presses);
    }
}
