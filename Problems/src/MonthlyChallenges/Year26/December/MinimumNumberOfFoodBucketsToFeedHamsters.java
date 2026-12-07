package MonthlyChallenges.Year26.December;

public class MinimumNumberOfFoodBucketsToFeedHamsters {

    public static void main(String[] args) {
        MinimumNumberOfFoodBucketsToFeedHamsters solution = new MinimumNumberOfFoodBucketsToFeedHamsters();

        String[] tests = {"H..H", ".H.H.", ".HHH.", "HH.H", "H.HH", "H", ".", ".HH.H"};
        int[] answers = {2, 1, -1, -1, -1, -1, 0, 2};

        for (int i = 0; i < tests.length; i++) {
            System.out.println("Test " + i + ": " + (answers[i] == solution.minimumBuckets(tests[i])));
        }
    }

    /**
     * LeetCode №2086. Minimum Number of Food Buckets to Feed the Hamsters.
     * <p>
     * Complexity - O(N)
     * Memory - O(1)
     *
     * @param hamsters - a string representing a line of hamsters. Where 'H' is a hamster, '.' is an empty spot.
     * @return - the minimum number of food buckets you should place at empty indices to feed all the hamsters.
     * If it is impossible to feed all of them returns -1.
     */
    public int minimumBuckets(String hamsters) {
        final char HAMSTER = 'H';

        if (hamsters.length() == 1) {
            return hamsters.charAt(0) == HAMSTER ? -1 : 0;
        }

        int lastIdx = hamsters.length() - 1;

        int buckets = 0;

        int prevBucket = -1;
        if (hamsters.charAt(0) == HAMSTER) {
            if (hamsters.charAt(1) == HAMSTER) return -1;
            prevBucket = 1;
            buckets++;
        }

        for (int i = 1; i < lastIdx; i++) {
            char curCell = hamsters.charAt(i);

            if (curCell == HAMSTER && prevBucket != (i - 1)) {
                if (hamsters.charAt(i + 1) == HAMSTER) {
                    if (hamsters.charAt(i - 1) == HAMSTER) return -1;
                    prevBucket = i - 1;
                } else {
                    prevBucket = i + 1;
                }
                buckets++;
            }
        }

        if (hamsters.charAt(lastIdx) == HAMSTER) {
            if (hamsters.charAt(lastIdx - 1) == HAMSTER) return -1;
            if (prevBucket != (lastIdx - 1)) buckets++;
        }

        return buckets;
    }
}
