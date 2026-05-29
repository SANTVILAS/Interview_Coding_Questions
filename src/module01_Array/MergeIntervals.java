package module01_Array;

import java.util.*;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        // Step 1: Sort by starting time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        // First interval
        int[] current = intervals[0];
        result.add(current);

        // Step 2: Traverse intervals
        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            // Overlapping condition
            if (next[0] <= current[1]) {

                // Merge intervals
                current[1] = Math.max(current[1], next[1]);

            } else {

                // No overlap
                current = next;
                result.add(current);
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {

        int[][] intervals = {
                {1,3},
                {2,6},
                {8,10},
                {15,18}
        };

        int[][] ans = merge(intervals);

        for (int[] arr : ans) {
            System.out.println(Arrays.toString(arr));
        }
    }
}
