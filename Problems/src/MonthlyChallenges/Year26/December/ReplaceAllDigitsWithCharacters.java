package MonthlyChallenges.Year26.December;

public class ReplaceAllDigitsWithCharacters {
    public static void main(String[] args) {
        ReplaceAllDigitsWithCharacters solution = new ReplaceAllDigitsWithCharacters();

        String[] tests = {"a1c1e1", "a1b2c3d4e"};
        String[] answers = {"abcdef", "abbdcfdhe"};
        for (int i = 0; i < tests.length; i++) {
            System.out.println(solution.replaceDigits(tests[i]).equals(answers[i]));
        }
    }

    /**
     * LeetCode №1844. Replace All Digits with Characters.
     * <p>
     * Complexity - O(N)
     * Memory - O(N)
     *
     * @param s - a string of lowercase english letters and digits.
     * @return - s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.
     */
    public String replaceDigits(String s) {
        char[] letters = s.toCharArray();

        for (int i = 0; i < s.length() - 1; i += 2) {
            letters[i + 1] = (char) (letters[i] + Character.getNumericValue(letters[i + 1]));
        }

        return new String(letters);
    }
}
