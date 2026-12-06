package MonthlyChallenges.Year26.December;

import java.util.*;

public class ValidArrangementOfPairs {
    public static void main(String[] args) {
        ValidArrangementOfPairs solution = new ValidArrangementOfPairs();

        int[][][] tests = {
                {{5, 1}, {4, 5}, {11, 9}, {9, 4}},
                {{1, 3}, {3, 2}, {2, 1}},
                {{1, 2}, {1, 3}, {2, 1}},
                {{874, 518}, {649, 247}, {621, 559}, {774, 166}, {241, 168}, {835, 421}, {168, 835}, {835, 399},
                        {741, 436}, {958, 526}, {166, 578}, {734, 812}, {436, 297}, {813, 774}, {166, 559}, {518, 548},
                        {882, 719}, {559, 741}, {819, 621}, {720, 168}, {964, 187}, {518, 781}, {166, 781}, {781, 436},
                        {719, 958}, {342, 241}, {659, 392}, {27, 513}, {812, 468}, {513, 910}, {187, 848}, {510, 741},
                        {835, 392}, {813, 559}, {392, 848}, {964, 813}, {241, 958}, {958, 436}, {854, 241}, {813, 719},
                        {781, 421}, {421, 649}, {720, 910}, {510, 297}, {725, 835}, {848, 271}, {483, 578}, {848, 336},
                        {854, 592}, {559, 720}, {436, 399}, {297, 958}, {592, 483}, {526, 734}, {854, 813}, {40, 720},
                        {719, 510}, {548, 964}, {910, 882}, {342, 854}, {578, 518}, {399, 514}, {514, 813}, {22, 854},
                        {399, 342}, {336, 297}, {392, 271}, {813, 835}, {27, 166}, {436, 725}, {271, 854}, {468, 659},
                        {421, 166}, {168, 548}, {297, 526}, {271, 964}, {741, 725}, {548, 27}, {910, 510}, {559, 27},
                        {73, 40}, {526, 510}, {247, 819}, {725, 874}, {578, 342}, {297, 22}, {510, 813}}
        };
        int[][][] answers = {
                {{11, 9}, {9, 4}, {4, 5}, {5, 1}},
                {{1, 3}, {3, 2}, {2, 1}},
                {{1, 2}, {2, 1}, {1, 3}},
                {{73, 40}, {40, 720}, {720, 910}, {910, 510}, {510, 813}, {813, 835}, {835, 392}, {392, 271}, {271, 964},
                        {964, 813}, {813, 719}, {719, 510}, {510, 297}, {297, 22}, {22, 854}, {854, 813}, {813, 559},
                        {559, 27}, {27, 166}, {166, 781}, {781, 421}, {421, 166}, {166, 559}, {559, 720}, {720, 168},
                        {168, 548}, {548, 27}, {27, 513}, {513, 910}, {910, 882}, {882, 719}, {719, 958}, {958, 436},
                        {436, 725}, {725, 874}, {874, 518}, {518, 781}, {781, 436}, {436, 399}, {399, 342}, {342, 854},
                        {854, 592}, {592, 483}, {483, 578}, {578, 342}, {342, 241}, {241, 958}, {958, 526}, {526, 510},
                        {510, 741}, {741, 725}, {725, 835}, {835, 399}, {399, 514}, {514, 813}, {813, 774}, {774, 166},
                        {166, 578}, {578, 518}, {518, 548}, {548, 964}, {964, 187}, {187, 848}, {848, 336}, {336, 297},
                        {297, 526}, {526, 734}, {734, 812}, {812, 468}, {468, 659}, {659, 392}, {392, 848}, {848, 271},
                        {271, 854}, {854, 241}, {241, 168}, {168, 835}, {835, 421}, {421, 649}, {649, 247}, {247, 819},
                        {819, 621}, {621, 559}, {559, 741}, {741, 436}, {436, 297}, {297, 958}}
        };

        for (int i = 0; i < tests.length; i++) {
            int[][] result = solution.validArrangement(tests[i]);
            System.out.println(Arrays.deepToString(result));
            System.out.println(Arrays.deepToString(answers[i]));
            System.out.println("---");
        }
    }

    private Map<Integer, Deque<Integer>> graph;

    /**
     * LeetCode №2097. Valid Arrangement of Pairs.
     * <p>
     * An arrangement of pairs is valid if for every index i where 1 <= i < pairs.length, we have end_(i-1) == start_i.
     *
     * @param pairs - an array of pairs, where pairs[i] = [startNode, endNode] representing edges on a graph.
     * @return - any valid arrangement of pairs.
     */
    public int[][] validArrangement(int[][] pairs) {
        graph = new HashMap<>();

        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];

            if (!graph.containsKey(start)) graph.put(start, new ArrayDeque<>());
            graph.get(start).offer(end);

            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
        }

        int startOfPath = pairs[0][0];

        for (int candidate : outDegree.keySet()) {
            if (outDegree.get(candidate) == (inDegree.getOrDefault(candidate, 0) + 1)) {
                startOfPath = candidate;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        dfs(startOfPath, path);

        return convertPathToResult(pairs, path);
    }

    private int[][] convertPathToResult(int[][] pairs, List<Integer> path) {
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];

        for (int i = 1; i < path.size(); i++) {
            result[i - 1][0] = path.get(i - 1);
            result[i - 1][1] = path.get(i);
        }

        return result;
    }

    private void dfs(int node, List<Integer> result) {
        Deque<Integer> neighbours = graph.get(node);
        if (neighbours != null) {
            while (!neighbours.isEmpty()) {
                dfs(neighbours.poll(), result);
            }
        }
        result.add(node);
    }

    private Map<Integer, List<Integer>> endsToNextIndex;
    private final List<Integer> EMPTY = new ArrayList<>();

    public int[][] validArrangementTLE(int[][] pairs) {
        endsToNextIndex = new HashMap<>();
        int length = pairs.length;

        for (int i = 0; i < length; i++) {
            int start = pairs[i][0], end = pairs[i][1];

            if (!endsToNextIndex.containsKey(start)) {
                endsToNextIndex.put(start, new ArrayList<>());
            }
            endsToNextIndex.get(start).add(i);
        }

        for (int headCandidate = 0; headCandidate < length; headCandidate++) {
            List<Integer> path = new ArrayList<>();
            boolean[] used = new boolean[length];
            used[headCandidate] = true;

            if (dfsBacktrack(headCandidate, 1, pairs, used, path)) {
                return convertPath(pairs, path);
            }
        }

        return new int[0][0];
    }

    private boolean dfsBacktrack(int node, int usedNodes, int[][] pairs, boolean[] used, List<Integer> path) {
        if (usedNodes == pairs.length) {
            path.add(node);
            return true;
        }

        for (int nextNodeIdx : endsToNextIndex.getOrDefault(pairs[node][1], EMPTY)) {
            if (used[nextNodeIdx]) continue;

            used[nextNodeIdx] = true;
            if (dfsBacktrack(nextNodeIdx, usedNodes + 1, pairs, used, path)) {
                path.add(node);
                return true;
            }
            used[nextNodeIdx] = false;
        }

        return false;
    }

    private int[][] convertPath(int[][] pairs, List<Integer> path) {
        int[][] result = new int[pairs.length][];

        for (int i = 0, j = path.size() - 1; j >= 0; i++, j--) {
            result[i] = pairs[path.get(j)];
        }

        return result;
    }
}
