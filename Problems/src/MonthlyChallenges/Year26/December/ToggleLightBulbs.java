package MonthlyChallenges.Year26.December;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ToggleLightBulbs {

    /**
     * LeetCode №3842. Toggle Light Bulbs.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     *
     * @param bulbs - an array of integers. 1 <= bulbs.length <= 100, 1 <= bulbs[i] <= 100.
     * @return - the list of integers denoting the light bulbs that are on in the end, sorted in ascending order.
     */
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] status = new boolean[101];
        for (int bulb : bulbs) status[bulb] = !status[bulb];

        List<Integer> result = new ArrayList<>();

        for (int i = 1; i < status.length; i++) {
            if (status[i]) result.add(i);
        }

        return result;
    }

    /**
     * LeetCode №3842. Toggle Light Bulbs.
     * <p>
     * Complexity - O(NlogN)
     * Memory - O(1)
     *
     * @param bulbs - an array of integers. 1 <= bulbs.length <= 100, 1 <= bulbs[i] <= 100.
     * @return - the list of integers denoting the light bulbs that are on in the end, sorted in ascending order.
     */
    public List<Integer> toggleLightBulbsSlow(List<Integer> bulbs) {
        Collections.sort(bulbs);

        List<Integer> result = new ArrayList<>();

        int prev = bulbs.get(0);
        boolean on = true;

        for (int i = 1; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);

            if (bulb == prev) {
                on = !on;
            } else {
                if (on) {
                    result.add(prev);
                }
                prev = bulb;
                on = true;
            }
        }

        if (on) result.add(prev);

        return result;
    }
}
