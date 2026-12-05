package MonthlyChallenges.Year26.December;

import java.util.ArrayDeque;
import java.util.Deque;

public class ResultingStringAfterAdjacentRemovals {
    public static void main(String[] args) {
        ResultingStringAfterAdjacentRemovals solution = new ResultingStringAfterAdjacentRemovals();

        String[] tests = {"abc", "adcb", "zadb", "dbabacb"};
        String[] answers = {"c", "", "db", "b"};
        for (int i = 0; i < tests.length; i++) {
            System.out.println(solution.resultingString(tests[i]).equals(answers[i]));
        }
    }

    /**
     * LeetCode №3561. Resulting String After Adjacent Removals.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     * <p>
     * An operation:
     * * Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either
     * * order (e.g., 'a' and 'b', or 'b' and 'a'). ('a' and 'z' are consecutive)
     * * Shift the remaining characters to the left to fill the gap.
     *
     * @param s - a string of english lowercase letters.
     * @return - the resulting string after no more operations can be performed.
     */
    public String resultingString(String s) {
        Deque<Integer> stack = new ArrayDeque<Integer>();

        for (int i = 0; i < s.length(); i++) {
            int current = s.charAt(i) - 'a';
            int left = (current + 25) % 26;
            int right = (current + 1) % 26;

            if (stack.isEmpty()) {
                stack.push(current);
                continue;
            }

            int prev = stack.peek();
            if (prev == left || prev == right) {
                stack.pop();
            } else {
                stack.push(current);
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append((char) (stack.pop() + 'a'));
        }

        return result.reverse().toString();
    }
}
